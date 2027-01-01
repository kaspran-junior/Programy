package com.example.restapi.controller;

import com.example.restapi.model.Book;
import com.example.restapi.rository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;

    @GetMapping("/{bookId}")
    public ResponseEntity<Book> getBooks(@PathVariable String bookId){
        Book book = bookRepository.findById(bookId).orElseThrow();
        return new ResponseEntity<>(book, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(){
        List<Book> book = bookRepository.findAll();
        return new ResponseEntity<>(book, HttpStatus.OK);
    }

    

}
