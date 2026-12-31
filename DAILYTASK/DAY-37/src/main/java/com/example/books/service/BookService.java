package com.example.books.service;

import com.example.books.dto.BookRequest;
import com.example.books.model.Book;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final ConcurrentHashMap<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public BookService() {
        create(new BookRequest("Clean Code", "Robert C. Martin", "sam.reader@example.com"));
        create(new BookRequest("Effective Java", "Joshua Bloch", "alex.dev@example.com"));
    }

    public Book create(BookRequest request) {
        long id = sequence.incrementAndGet();
        Book book = new Book(id, request.title(), request.author(), request.ownerEmail());
        books.put(id, book);
        return book;
    }

    public List<Book> findAll() {
        return books.values().stream().sorted(Comparator.comparing(Book::id)).toList();
    }

    public Book findById(long id) {
        return books.get(id);
    }

    public Book update(long id, BookRequest request) {
        if (!books.containsKey(id)) return null;
        Book updated = new Book(id, request.title(), request.author(), request.ownerEmail());
        books.put(id, updated);
        return updated;
    }

    public boolean delete(long id) {
        return books.remove(id) != null;
    }

    public int count() {
        return books.size();
    }
}
