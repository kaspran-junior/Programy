package com.example.restapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "book")
@Getter
@Setter
public class Book {
    @Id
    private String id = UUID.randomUUID().toString();

    @Column(name = "name")
    private String name;


    private String author;
}
