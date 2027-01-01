package com.example.restapi.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@RequiredArgsConstructor
@JsonPropertyOrder({
        "id",
        "acName",
        "name",
        "lastname",
        "email",
        "limit",
        "wypo",
})
public class User {
    @Id
    @Column(name = "id")
    private String id = UUID.randomUUID().toString();

    @Column(name = "name")
    private String name;

    @Column(name = "lastname")
    private String lastname;

    @Column(name = "borrow_limit")
    private int limit;

    @Column(name = "email")
    private String email;

    @Column(name = "wypozyczone")
    private int wypo;

    @Column(name = "acNAme")
    private String acName;
}
