
package com.day27.booksapi.service;

import com.day27.booksapi.model.Book;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Book create(Book book) {
        long id = idGenerator.getAndIncrement();

        Book saved = new Book(
                id,
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getPrice()
        );

        books.put(id, saved);
        return saved;
    }

    public List<Book> findAll() {
        return books.values().stream()
                .sorted(Comparator.comparing(Book::getId))
                .toList();
    }

    public Book findById(Long id) {
        return books.get(id);
    }

    public Book update(Long id, Book input) {
        if (!books.containsKey(id)) {
            return null;
        }

        Book updated = new Book(
                id,
                input.getTitle(),
                input.getAuthor(),
                input.getGenre(),
                input.getPrice()
        );

        books.put(id, updated);
        return updated;
    }

    // PATCH - Partial update
    public Book patch(Long id, Map<String, Object> updates) {
        Book existing = books.get(id);

        if (existing == null) {
            return null;
        }

        String title = existing.getTitle();
        String author = existing.getAuthor();
        String genre = existing.getGenre();
        Double price = existing.getPrice();

        for (Map.Entry<String, Object> entry : updates.entrySet()) {
            switch (entry.getKey()) {
                case "title" ->
                        title = (String) entry.getValue();

                case "author" ->
                        author = (String) entry.getValue();

                case "genre" ->
                        genre = (String) entry.getValue();

                case "price" ->
                        price = ((Number) entry.getValue()).doubleValue();

                default ->
                        throw new IllegalArgumentException(
                                "Unknown field: " + entry.getKey()
                        );
            }
        }

        Book updated = new Book(id, title, author, genre, price);
        books.put(id, updated);

        return updated;
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }

    public List<Book> search(String title, String author, String genre) {
        return books.values().stream()
                .filter(b -> matches(b.getTitle(), title))
                .filter(b -> matches(b.getAuthor(), author))
                .filter(b -> matches(b.getGenre(), genre))
                .sorted(Comparator.comparing(Book::getId))
                .toList();
    }

    // Search books written by a particular author
    public List<Book> findByAuthor(String author) {
        return books.values().stream()
                .filter(book -> book.getAuthor() != null
                        && book.getAuthor().equalsIgnoreCase(author))
                .sorted(Comparator.comparing(Book::getId))
                .toList();
    }

    private boolean matches(String value, String query) {
        return query == null || query.isBlank()
                || (value != null
                && value.toLowerCase().contains(query.toLowerCase()));
    }
}
