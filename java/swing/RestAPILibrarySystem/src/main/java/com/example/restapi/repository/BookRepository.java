package com.example.restapi.repository;

import com.example.restapi.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book,String> {
    @Override
    List<Book> findAll();

    @Override
    Optional<Book> findById(String id);
}
