package com.example.restapi.model;

import com.example.restapi.controller.BookController;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
    private String id = UUID.randomUUID().toString().replace(" ","");

    @Column(name = "name")
    private String name;

    private String author;
}
