package com.example.restapi.repository;

import com.example.restapi.model.Book;
import com.example.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository  extends JpaRepository<User,String> {
    @Override
    List<User> findAll();

    @Override
    Optional<User> findById(String id);

    boolean existsByNazwaKonta(String nazwaKonta);
}
