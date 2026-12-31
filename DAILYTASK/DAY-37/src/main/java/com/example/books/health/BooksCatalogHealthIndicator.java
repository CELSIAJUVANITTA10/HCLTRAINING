package com.example.books.health;

import com.example.books.service.BookService;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class BooksCatalogHealthIndicator implements HealthIndicator {
    private final BookService bookService;

    public BooksCatalogHealthIndicator(BookService bookService) {
        this.bookService = bookService;
    }

    @Override
    public Health health() {
        int totalBooks = bookService.count();
        // This demo catalog is an in-memory store, so availability means the service is reachable.
        return Health.up()
                .withDetail("component", "books-catalog")
                .withDetail("storage", "in-memory")
                .withDetail("bookCount", totalBooks)
                .build();
    }
}
