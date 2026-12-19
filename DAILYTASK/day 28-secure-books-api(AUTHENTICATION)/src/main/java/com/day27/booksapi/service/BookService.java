package com.day27.booksapi.service;

import com.day27.booksapi.model.Book;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();

    public BookService() {
        add(new Book(null, "Effective Java", "Joshua Bloch", "Programming"));
        add(new Book(null, "Clean Code", "Robert C. Martin", "Programming"));
        add(new Book(null, "The Hobbit", "J.R.R. Tolkien", "Fantasy"));
    }

    public List<Book> findAll() {
        return books.values().stream().sorted(Comparator.comparing(Book::getId)).toList();
    }
    public Optional<Book> findById(Long id) { return Optional.ofNullable(books.get(id)); }
    public Book add(Book book) {
        long id = ids.incrementAndGet();
        Book saved = new Book(id, book.getTitle(), book.getAuthor(), book.getGenre());
        books.put(id, saved);
        return saved;
    }
    public Optional<Book> update(Long id, Book input) {
        if (!books.containsKey(id)) return Optional.empty();
        Book updated = new Book(id, input.getTitle(), input.getAuthor(), input.getGenre());
        books.put(id, updated);
        return Optional.of(updated);
    }
    public Optional<Book> patch(Long id, Map<String, String> changes) {
        Book existing = books.get(id);
        if (existing == null) return Optional.empty();
        if (changes.containsKey("title")) existing.setTitle(changes.get("title"));
        if (changes.containsKey("author")) existing.setAuthor(changes.get("author"));
        if (changes.containsKey("genre")) existing.setGenre(changes.get("genre"));
        return Optional.of(existing);
    }
    public boolean delete(Long id) { return books.remove(id) != null; }
    public List<Book> search(String keyword) {
        String q = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT);
        return findAll().stream().filter(b ->
                b.getTitle().toLowerCase(Locale.ROOT).contains(q)
                || b.getAuthor().toLowerCase(Locale.ROOT).contains(q)
                || b.getGenre().toLowerCase(Locale.ROOT).contains(q)).toList();
    }
}
