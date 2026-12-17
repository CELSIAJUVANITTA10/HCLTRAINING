package com.day27.booksapi.service;

import com.day27.booksapi.model.Author;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthorService {

    private final Map<Long, Author> authors = new ConcurrentHashMap<>();

    public AuthorService() {
        authors.put(1L, new Author(1L, "Joshua Bloch"));
        authors.put(2L, new Author(2L, "Robert C. Martin"));
    }

    public Author findById(Long id) {
        return authors.get(id);
    }
}