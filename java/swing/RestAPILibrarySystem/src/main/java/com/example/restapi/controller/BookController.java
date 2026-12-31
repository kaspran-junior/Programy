package com.example.restapi.controller;

import com.example.restapi.model.Book;
import com.example.restapi.model.User;
import com.example.restapi.repository.BookRepository;
import com.example.restapi.repository.UserRepository;
import com.example.restapi.status.BookStatus;
import io.micrometer.common.lang.NonNullApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;

    private final UserRepository userRepository;

    @GetMapping("/{bookId}")
    public ResponseEntity<?> getBooks(@PathVariable String bookId) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent()) {
            return new ResponseEntity<>(book.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Nie ma książki o tym id", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/getAllBooks")
    public ResponseEntity<?> getAllBooks() {
        List<Book> book = bookRepository.findAll();
        if (book.isEmpty()) {
            return new ResponseEntity<>("Nie ma żadnych książek", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(book, HttpStatus.OK);
    }

    @PostMapping("/addBooks")
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        Book savedBook = bookRepository.save(book);
        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }

    @GetMapping("/converter")
    public String createBookId(@RequestBody Book book) {

        String text = book.getAuthor() + book.getName();

        int id = text.hashCode();

        return Integer.toHexString(id).toUpperCase();
    }

    @DeleteMapping("/delete/{bookId}")
    public ResponseEntity<?> deleteBookPerId(@PathVariable String bookId) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isEmpty()) {
            return new ResponseEntity<>("Nie ma książki o tym id", HttpStatus.NOT_FOUND);
        }
        bookRepository.deleteById(bookId);
        return new ResponseEntity<>(book.get(), HttpStatus.OK);
    }

    @DeleteMapping("/deleteAllBooks")
    public ResponseEntity<?> deleteAllBooks() {
        List<Book> books = bookRepository.findAll();
        if (books.isEmpty()) {
            return new ResponseEntity<>("Nie ma żadnych książek", HttpStatus.NOT_FOUND);
        }
        bookRepository.deleteAll();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @PatchMapping("/changeStatus/{bookId}")
    public ResponseEntity<?> changeStatusPerId(
            @PathVariable String bookId,
            @RequestBody Map<String, BookStatus> body) {
        Optional<Book> optionalBook = bookRepository.findById(bookId);

        if (optionalBook.isEmpty()) {
            return new ResponseEntity<>("Nie ma książki o tym id", HttpStatus.NOT_FOUND);
        }

        BookStatus newStatus = body.get("status");
        if (newStatus == null) {
            return new ResponseEntity<>("Brak pola status", HttpStatus.BAD_REQUEST);
        }

        Book bookToUpdate = optionalBook.get();
        bookToUpdate.setStatus(newStatus);
        bookRepository.save(bookToUpdate);

        return new ResponseEntity<>("Poprawnie zmieniono status", HttpStatus.OK);
    }

    @PostMapping("/borrow")
    public ResponseEntity<?> borrow(@RequestBody Map<String, String> map) {
        if(map.get("id").isBlank()){
            return new ResponseEntity<>("Podaj id",HttpStatus.LENGTH_REQUIRED);
        }
        if(map.get("time").isBlank()){
            return new ResponseEntity<>("Podaj czas na który chcesz wyporzyczyć książkę",HttpStatus.LENGTH_REQUIRED);
        }

        if(map.get("userId").isBlank()){
            return new ResponseEntity<>("Podaj nazwę użytkownika",HttpStatus.LENGTH_REQUIRED);
        }

        try {
            int time = Integer.parseInt(map.get("time"));
            if(time<1){
                return new ResponseEntity<>("Czas wyporzyczenia musi być dodatni",HttpStatus.BAD_REQUEST);
            }

            Optional<Book> book = bookRepository.findById(map.get("id"));
            Optional<User> user = userRepository.findById(map.get("userId"));
            if (book.isPresent()) {
                if(user.isPresent()) {
                    if(user.get().getWypo() >= user.get().getLimit()){
                        return new ResponseEntity<>("Użytkownik wykożystał swój limit książek",HttpStatus.BAD_REQUEST);
                    }
                    if (book.get().getStatus().equals(BookStatus.AVALIABLE)) {
                        book.get().setOwner(map.get("UserId"));
                        book.get().setStatus(BookStatus.BORROWED);
                        bookRepository.save(book.get());
                        return new ResponseEntity<>("Książka " + book.get().getName() +
                                " (id: " + map.get("id") + ") została wyporzyczona poprawnie na " +
                                map.get("time") + " dni dla użytkownika " + map.get("acName"), HttpStatus.OK);
                    } else {
                        return new ResponseEntity<>("Ta książka jest zajęta", HttpStatus.BAD_REQUEST);
                    }
                }else{
                    return new ResponseEntity<>("Nie ma takiego użytkownika",HttpStatus.BAD_REQUEST);
                }
            } else {
                return new ResponseEntity<>("Nie ma książki o tym id", HttpStatus.NOT_FOUND);
            }
        }catch (NumberFormatException e){
            return new ResponseEntity<>("Padaj poprawny format dla czas",HttpStatus.BAD_REQUEST);
        }
    }
    //Do poprawy
    @PostMapping("/returnBook/{bookId}")
    public ResponseEntity<?> returnBook(@PathVariable String bookId) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent()) {
            if (book.get().getStatus().equals(BookStatus.BORROWED)) {
                book.get().setOwner("Biblioteka");
                book.get().setStatus(BookStatus.AVALIABLE);
                return new ResponseEntity<>("Książka " + book.get().getName() +
                        " (id: " + bookId + ") została zwrócona poprawnie przez " +
                        userRepository.findById(book.get().getOwner()).get().getAcName() , HttpStatus.OK);
            }else{
                return new ResponseEntity<>("Nie można zwrócić książki",HttpStatus.BAD_REQUEST);
            }
        } else {
            return new ResponseEntity<>("Nie ma książki o tym id", HttpStatus.NOT_FOUND);
        }
    }


    @PostMapping("/addUser")
    public ResponseEntity<?> addUser(@RequestBody Map<String,String> map){
        String name = map.get("name");
        String lastname = map.get("lastname");
        String email = map.get("email");
        String nazwaKonta = map.get("acName");

        if(userRepository.existsByAcName(nazwaKonta)){
            return new ResponseEntity<>("Ta nazwa konta już istnieje",HttpStatus.BAD_REQUEST);
        }

        if(map.get("limit").matches(".*\\D.*")){
            return new ResponseEntity<>("Podaj limit w poprawnej formie",HttpStatus.BAD_REQUEST);
        }
        int limit = Integer.parseInt(map.get("limit"));
        if(name.matches(".*\\d.*") || lastname.matches(".*\\d.*") || name.matches(".*\\W.*") || lastname.matches(".*\\W.*")){
            return new ResponseEntity<>("Imie ani nazwisko nie mogą mieć cyfr ani znaków specjalnych",HttpStatus.BAD_REQUEST);
        }
        User userToSave = new User();
        userToSave.setAcName(nazwaKonta);
        userToSave.setName(name);
        userToSave.setLastname(lastname);
        userToSave.setLimit(limit);
        userToSave.setEmail(email);
        userToSave.setWypo(0);


        userRepository.save(userToSave);

        return new ResponseEntity<>("Poprawie dodano nowego użytkownika",HttpStatus.CREATED);
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<?> getAllUsers(){
        List<User> users = userRepository.findAll();

        if(users.isEmpty()){
            return new ResponseEntity<>("Niw ma żadnych użytkowników",HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(users,HttpStatus.OK);
        }
    }

    @DeleteMapping("/deleteUser/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable String userId){
        Optional<User> user = userRepository.findById(userId);

        if(user.isPresent()){
            userRepository.deleteById(userId);
            return new ResponseEntity<>("Poprawnie usunięto użytkownika",HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Nie znaleziona użytkownika",HttpStatus.NOT_FOUND);
        }
    }
}


