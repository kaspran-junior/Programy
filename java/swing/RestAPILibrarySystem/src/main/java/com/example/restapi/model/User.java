package com.example.restapi.model;

import com.example.restapi.status.BookStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.apachecommons.CommonsLog;

import java.util.UUID;

@Entity
@Table(name = "user")
@Getter
@Setter
@RequiredArgsConstructor
public class User {
    @Id
    @Column(name = "id")
    private String  id = UUID.randomUUID().toString();

    @Column(name = "name")
    private String name;

    @Column(name = "lastname")
    private String lastname;

    @Column(name = "limit")
    private int limit;

    @Column(name = "email")
    private String email;
}
