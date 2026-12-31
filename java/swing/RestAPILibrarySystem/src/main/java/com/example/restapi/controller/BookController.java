
package com.example.restapi.controller;

import com.example.restapi.model.Book;
import com.example.restapi.model.User;
import com.example.restapi.repository.BookRepository;
import com.example.restapi.repository.UserRepository;
import com.example.restapi.status.BookStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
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

        String id = map.get("id");
        String timeString = map.get("time");
        String userId = map.get("userId");

        if (id == null || id.isBlank()) {
            return new ResponseEntity<>("Podaj id", HttpStatus.BAD_REQUEST);
        }

        if (timeString == null || timeString.isBlank()) {
            return new ResponseEntity<>("Podaj czas na który chcesz wypożyczyć książkę",
                    HttpStatus.BAD_REQUEST);
        }

        if (userId == null || userId.isBlank()) {
            return new ResponseEntity<>("Podaj nazwę użytkownika", HttpStatus.BAD_REQUEST);
        }

        try {
            int time = Integer.parseInt(timeString);

            if (time < 1) {
                return new ResponseEntity<>("Czas wypożyczenia musi być dodatni",
                        HttpStatus.BAD_REQUEST);
            }

            Optional<Book> book = bookRepository.findById(id);
            Optional<User> user = userRepository.findById(userId);

            if (book.isEmpty()) {
                return new ResponseEntity<>("Nie ma książki o tym id", HttpStatus.NOT_FOUND);
            }

            if (user.isEmpty()) {
                return new ResponseEntity<>("Nie ma takiego użytkownika", HttpStatus.NOT_FOUND);
            }

            if (user.get().getWypo() >= user.get().getLimit()) {
                return new ResponseEntity<>("Użytkownik wykorzystał swój limit książek",
                        HttpStatus.BAD_REQUEST);
            }

            if (book.get().getStatus() == BookStatus.AVALIABLE) {
                book.get().setOwner(userId);
                book.get().setStatus(BookStatus.BORROWED);
                book.get().setReturn_time(LocalDate.now().plusDays(time));

                user.get().setWypo(user.get().getWypo() + 1);

                bookRepository.save(book.get());
                userRepository.save(user.get());

                return new ResponseEntity<>(
                        "Książka " + book.get().getName() +
                                " (id: " + id + ") została wypożyczona poprawnie na " +
                                time + " dni dla użytkownika " + user.get().getAcName(),
                        HttpStatus.OK);

            } else {
                return new ResponseEntity<>("Ta książka jest zajęta", HttpStatus.BAD_REQUEST);
            }

        } catch (NumberFormatException e) {
            return new ResponseEntity<>("Podaj poprawny format czasu", HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/returnBook/{bookId}")
    public ResponseEntity<?> returnBook(@PathVariable String bookId) {

        Optional<Book> book = bookRepository.findById(bookId);

        if (book.isEmpty()) {
            return new ResponseEntity<>("Nie ma książki o tym id", HttpStatus.NOT_FOUND);
        }

        if (book.get().getStatus() != BookStatus.BORROWED) {
            return new ResponseEntity<>("Nie można zwrócić książki", HttpStatus.BAD_REQUEST);
        }

        // Pobieramy poprzedniego właściciela przed zmianą
        String ownerId = book.get().getOwner();

        Optional<User> user = userRepository.findById(ownerId);

        String userName = "Nieznany użytkownik";

        if (user.isPresent()) {
            userName = user.get().getAcName();

            // Zmniejszamy licznik wypożyczonych książek
            if (user.get().getWypo() > 0) {
                user.get().setWypo(user.get().getWypo() - 1);
            }

            userRepository.save(user.get());
        }

        book.get().setOwner("Biblioteka");
        book.get().setStatus(BookStatus.AVALIABLE);

        bookRepository.save(book.get());

        return new ResponseEntity<>(
                "Książka " + book.get().getName() +
                        " (id: " + bookId + ") została zwrócona poprawnie przez " +
                        userName,
                HttpStatus.OK);
    }

    @PostMapping("/addUser")
    public ResponseEntity<?> addUser(@RequestBody Map<String, String> map) {

        String name = map.get("name");
        String lastname = map.get("lastname");
        String email = map.get("email");
        String nazwaKonta = map.get("acName");
        String limitString = map.get("limit");

        // Sprawdzamy puste pola
        if (name == null || name.isBlank() ||
                lastname == null || lastname.isBlank() ||
                email == null || email.isBlank() ||
                nazwaKonta == null || nazwaKonta.isBlank() ||
                limitString == null || limitString.isBlank()) {

            return new ResponseEntity<>("Wszystkie pola są wymagane",
                    HttpStatus.BAD_REQUEST);
        }

        if (userRepository.existsByAcName(nazwaKonta)) {
            return new ResponseEntity<>("Ta nazwa konta już istnieje",
                    HttpStatus.BAD_REQUEST);
        }

        int limit;

        try {
            limit = Integer.parseInt(limitString);

            if (limit < 1) {
                return new ResponseEntity<>("Limit musi być dodatni",
                        HttpStatus.BAD_REQUEST);
            }

        } catch (NumberFormatException e) {
            return new ResponseEntity<>("Podaj limit w poprawnej formie",
                    HttpStatus.BAD_REQUEST);
        }

        if (name.matches(".*[^\\p{L}\\s-].*") ||
                lastname.matches(".*[^\\p{L}\\s-].*")) {

            return new ResponseEntity<>(
                    "Imię ani nazwisko nie mogą mieć cyfr ani znaków specjalnych",
                    HttpStatus.BAD_REQUEST);
        }

        User userToSave = new User();

        userToSave.setAcName(nazwaKonta);
        userToSave.setName(name);
        userToSave.setLastname(lastname);
        userToSave.setLimit(limit);
        userToSave.setEmail(email);
        userToSave.setWypo(0);

        userRepository.save(userToSave);

        return new ResponseEntity<>("Poprawnie dodano nowego użytkownika",
                HttpStatus.CREATED);
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<?> getAllUsers() {

        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            return new ResponseEntity<>("Nie ma żadnych użytkowników",
                    HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(users, HttpStatus.OK);
        }
    }

    @DeleteMapping("/deleteUser/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable String userId) {

        Optional<User> user = userRepository.findById(userId);

        if (user.isPresent()) {
            userRepository.deleteById(userId);

            return new ResponseEntity<>("Poprawnie usunięto użytkownika",
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Nie znaleziono użytkownika",
                    HttpStatus.NOT_FOUND);
        }
    }
}
