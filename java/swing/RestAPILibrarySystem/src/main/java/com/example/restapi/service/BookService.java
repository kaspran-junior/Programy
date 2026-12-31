package com.example.restapi.service;


import com.example.restapi.exeption.BookNotFoundException;
import com.example.restapi.exeption.IllegalBookArgumentException;
import com.example.restapi.model.Book;
import com.example.restapi.repository.BookRepository;
import com.example.restapi.repository.UserRepository;
import com.example.restapi.status.BookStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Getter
@Setter
@Service
public class BookService {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public Book getBook(String bookId){
        return bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException("Nie ma książki o tym id: " + bookId));
    }

    public List<Book> getAllBooks(){
        List<Book> books = bookRepository.findAll();

        if (books.isEmpty()) {
            throw new BookNotFoundException("Nie ma żadnych książek");
        }else{
            return books;
        }
    }

    public String addBook(Book book){
        if(book.getAuthor() == null || book.getName() == null || book.getAuthor().isBlank() || book.getName().isBlank()){
                throw new IllegalBookArgumentException("Niepoprawny typ danych");
        }else{
            return "Poprawnie dodano książkę";
        }
    }

    public String deleteBook(String bookId){
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isEmpty()) {
            throw new BookNotFoundException("Nie ma książki o tym id:" + bookId);
        }
        bookRepository.deleteById(bookId);
        return "Poprawnie usunięto książkę";
    }

    public String changeStatus(String bookId, BookStatus status){
        Optional<Book> optionalBook = bookRepository.findById(bookId);

        if (optionalBook.isEmpty()) {
            throw new IllegalBookArgumentException("Nie znaleziono książki");
        }

        if (status == null) {
            throw new IllegalBookArgumentException("Podaj status");
        }

        Book bookToUpdate = optionalBook.get();
        bookToUpdate.setStatus(status);

        bookRepository.save(bookToUpdate);

        return "Poprawnie zmieniono status";
    }
}
