package com.example.restapi.service;


import com.example.restapi.exeption.ObjectNotFoundException;
import com.example.restapi.exeption.IllegalObjectArgumentException;
import com.example.restapi.exeption.LengthRequiredException;
import com.example.restapi.model.Book;
import com.example.restapi.model.User;
import com.example.restapi.repository.BookRepository;
import com.example.restapi.repository.UserRepository;
import com.example.restapi.status.BookStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
@Getter
@Setter
@Service
public class BookService {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public Book getBook(String bookId){
        return bookRepository.findById(bookId).orElseThrow(() -> new ObjectNotFoundException("Nie ma książki o tym id: " + bookId));
    }

    public List<Book> getAllBooks(){
        List<Book> books = bookRepository.findAll();

        if (books.isEmpty()) {
            throw new ObjectNotFoundException("Nie ma żadnych książek");
        }else{
            return books;
        }
    }

    public String addBook(Book book){
        if(book.getAuthor() == null || book.getName() == null || book.getAuthor().isBlank() || book.getName().isBlank()){
                throw new IllegalObjectArgumentException("Niepoprawny typ danych");
        }else{
            return "Poprawnie dodano książkę";
        }
    }

    public String deleteBook(String bookId){
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isEmpty()) {
            throw new ObjectNotFoundException("Nie ma książki o tym id:" + bookId);
        }
        bookRepository.deleteById(bookId);
        return "Poprawnie usunięto książkę";
    }

    public String changeStatus(String bookId, BookStatus status){
        Optional<Book> optionalBook = bookRepository.findById(bookId);

        if (optionalBook.isEmpty()) {
            throw new IllegalObjectArgumentException("Nie znaleziono książki");
        }

        if (status == null) {
            throw new IllegalObjectArgumentException("Podaj status");
        }

        Book bookToUpdate = optionalBook.get();
        bookToUpdate.setStatus(status);

        bookRepository.save(bookToUpdate);

        return "Poprawnie zmieniono status";
    }

    public String borrow(Map<String, String> map){
        String id = map.get("id");
        String timeString = map.get("time");
        String userId = map.get("userId");

        if (id == null || id.isBlank()) {
            throw new LengthRequiredException("Podaj id");
        }

        if (timeString == null || timeString.isBlank()) {
            throw new LengthRequiredException("Podaj czas na który chcesz wypożyczyć książkę");
        }

        if (userId == null || userId.isBlank()) {
            throw  new LengthRequiredException("Podaj nazwę użytkownika");
        }

        try {
            int time = Integer.parseInt(timeString);

            if (time < 1) {
                throw new IllegalObjectArgumentException("Czas wypożyczenia musi być dodatni");
            }

            Optional<Book> book = bookRepository.findById(id);
            Optional<User> user = userRepository.findById(userId);

            if (book.isEmpty()) {
                throw  new ObjectNotFoundException("Nie ma książki o tym id");
            }

            if (user.isEmpty()) {
                throw new ObjectNotFoundException("Nie ma takiego użytkownika");
            }

            if (user.get().getWypo() >= user.get().getLimit()) {
                throw new IllegalObjectArgumentException("Użytkownik wykorzystał swój limit książek");
            }

            if (book.get().getStatus() == BookStatus.AVALIABLE) {
                book.get().setOwner(userId);
                book.get().setStatus(BookStatus.BORROWED);
                book.get().setReturn_time(LocalDate.now().plusDays(time));

                user.get().setWypo(user.get().getWypo() + 1);

                bookRepository.save(book.get());
                userRepository.save(user.get());

                return "Książka " + book.get().getName() +
                                " (id: " + id + ") została wypożyczona poprawnie na " +
                                time + " dni dla użytkownika " + user.get().getAcName();

            } else {
                throw new IllegalObjectArgumentException("Ta książka jest zajęta");
            }

        } catch (NumberFormatException e) {
            throw new IllegalObjectArgumentException("Podaj poprawny format czasu");
        }
    }

    public String returnBook(String bookId){
        Optional<Book> book = bookRepository.findById(bookId);

        if (book.isEmpty()) {
            throw new ObjectNotFoundException("Nie ma książki o tym id");
        }

        if (book.get().getStatus() != BookStatus.BORROWED) {
            throw new IllegalObjectArgumentException("Nie można zwrócić książki");
        }

        String ownerId = book.get().getOwner();

        Optional<User> user = userRepository.findById(ownerId);

        String userName = "Nieznany użytkownik";

        if (user.isPresent()) {
            userName = user.get().getAcName();

            if (user.get().getWypo() > 0) {
                user.get().setWypo(user.get().getWypo() - 1);
            }

            userRepository.save(user.get());
        }

        book.get().setOwner("Biblioteka");
        book.get().setStatus(BookStatus.AVALIABLE);

        bookRepository.save(book.get());

        return "Książka " + book.get().getName() + " (id: " + bookId + ") została zwrócona poprawnie przez ";
    }
}
