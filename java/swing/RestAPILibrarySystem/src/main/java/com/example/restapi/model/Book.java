package com.example.restapi.model;

import com.example.restapi.status.BookStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import com.example.restapi.controller.BookController;
import com.example.restapi.rository.BookRepository;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "book")
@Getter
@Setter
@RequiredArgsConstructor
public class Book {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
//            = UUID.randomUUID().toString().replace(" ","");

    @Column(name = "name")
    private String name;

    @Column(name = "author")
    private String author;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private BookStatus status;
}
