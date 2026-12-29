package com.example.restapi.controller;

import com.example.restapi.model.Book;
import com.example.restapi.rository.BookRepository;
import com.example.restapi.status.BookStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;

    @GetMapping("/{bookId}")
    public ResponseEntity<?> getBooks(@PathVariable String bookId){
        Optional<Book> book = bookRepository.findById(bookId);
        if(book.isPresent()){
            return new ResponseEntity<>(book.get(), HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Nie ma książki o tym id", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/getAllBooks")
    public ResponseEntity<?> getAllBooks(){
        List<Book> book = bookRepository.findAll();
        if(book.isEmpty()){
            return new ResponseEntity<>("Nie ma żadnych książek", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(book, HttpStatus.OK);
    }

    @PostMapping("/addBooks")
    public ResponseEntity<?> addBook(@RequestBody Book book){
        Book savedBook = bookRepository.save(book);
        return new ResponseEntity<>(savedBook,HttpStatus.CREATED);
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

}
