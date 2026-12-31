package com.example.restapi.model;

import com.example.restapi.status.BookStatus;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "book")
@Getter
@Setter
@RequiredArgsConstructor
@JsonPropertyOrder({
        "id",
        "name",
        "author",
        "status",
        "owner"
})
public class Book {

    @Id
    @Column(name = "id")
    private String id = UUID.randomUUID().toString();

    @Column(name = "name")
    private String name;

    @Column(name = "author")
    private String author;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private BookStatus status;

    @Column(name = "owner")
    private String owner;

    @Column(name = "return_time")
    private LocalDate return_time;
}