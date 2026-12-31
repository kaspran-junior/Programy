
package com.example.restapi.controller;

import com.example.restapi.model.Book;
import com.example.restapi.model.User;
import com.example.restapi.repository.BookRepository;
import com.example.restapi.repository.UserRepository;
import com.example.restapi.service.BookService;
import com.example.restapi.service.UserService;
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

    private final BookService bookService;
    private final UserService userService;

    @GetMapping("/{bookId}")
    public ResponseEntity<?> getBooks(@PathVariable String bookId) {
        return new ResponseEntity<>(bookService.getBook(bookId),HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAllBooks() {
        return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        return new ResponseEntity<>(bookService.addBook(book),HttpStatus.OK);
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<?> deleteBookPerId(@PathVariable String bookId) {
        return new ResponseEntity<>(bookService.deleteBook(bookId),HttpStatus.OK);
    }

    @PatchMapping("/{bookId}/{status}")
    public ResponseEntity<?> changeStatusPerId(
            @PathVariable String bookId, @PathVariable BookStatus status) {

        return new ResponseEntity<>(bookService.changeStatus(bookId, status), HttpStatus.OK);
    }

    @PostMapping("/borrow")
    public ResponseEntity<?> borrow(@RequestBody Map<String, String> map) {
        return new ResponseEntity<>(bookService.borrow(map),HttpStatus.OK);
    }


    @PostMapping("/returnBook/{bookId}")
    public ResponseEntity<?> returnBook(@PathVariable String bookId) {
        return new ResponseEntity<>(bookService.returnBook(bookId),HttpStatus.OK);
    }
}
