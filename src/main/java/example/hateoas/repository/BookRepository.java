package com.example.hateoas.repository;

import com.example.hateoas.model.Book;
import java.util.*;

import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {
    private final Map<Long, Book> books = new HashMap<>();

    public BookRepository() {
        books.put(1L, new Book(1L, "Spring Boot in Action", "Craig Walls"));
        books.put(2L, new Book(2L, "Effective Java", "Joshua Bloch"));
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }
}
