package com.example.books.controller;

import com.example.books.dto.BookRequest;
import com.example.books.model.Book;
import com.example.books.service.BookService;
import io.micrometer.core.instrument.MeterRegistry;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private static final Logger log = LoggerFactory.getLogger(BookController.class);
    private final BookService bookService;
    private final MeterRegistry meterRegistry;

    public BookController(BookService bookService, MeterRegistry meterRegistry) {
        this.bookService = bookService;
        this.meterRegistry = meterRegistry;
    }

    @GetMapping
    public List<Book> getAll() {
        log.info("Listing books");
        meterRegistry.counter("books.api.requests", "operation", "list").increment();
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable long id) {
        log.info("Fetching book id={}", id);
        Book book = bookService.findById(id);
        if (book == null) {
            log.warn("Book not found id={}", id);
            return ResponseEntity.notFound().build();
        }
        meterRegistry.counter("books.api.requests", "operation", "get").increment();
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody BookRequest request) {
        log.info("Creating book title='{}' ownerEmail={}", request.title(), request.ownerEmail());
        Book created = bookService.create(request);
        meterRegistry.counter("books.api.requests", "operation", "create").increment();
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable long id, @Valid @RequestBody BookRequest request) {
        log.info("Updating book id={} ownerEmail={}", id, request.ownerEmail());
        Book updated = bookService.update(id, request);
        if (updated == null) return ResponseEntity.notFound().build();
        meterRegistry.counter("books.api.requests", "operation", "update").increment();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable long id) {
        log.info("Deleting book id={}", id);
        if (!bookService.delete(id)) return ResponseEntity.notFound().build();
        meterRegistry.counter("books.api.requests", "operation", "delete").increment();
        return ResponseEntity.ok(Map.of("message", "Book deleted"));
    }
}
