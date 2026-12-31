package com.example.restapi.service;


import com.example.restapi.exeption.BookNotFoundException;
import com.example.restapi.exeption.IllegalArgumentException;
import com.example.restapi.model.Book;
import com.example.restapi.repository.BookRepository;
import com.example.restapi.repository.UserRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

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

    public ResponseEntity<?> addBook(Book book){
        if(book.getAuthor() == null || book.getName() == null || book.getAuthor().isBlank() || book.getName().isBlank()){
                throw new IllegalArgumentException("Niepoprawny typ danych");
        }else{
            return new ResponseEntity<>("Poprawnie dodano książkę", HttpStatus.CREATED);
        }
    }
}
