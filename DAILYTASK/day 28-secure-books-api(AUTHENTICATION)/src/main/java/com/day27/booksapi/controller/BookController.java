package com.day27.booksapi.controller;

import com.day27.booksapi.model.Book;
import com.day27.booksapi.service.BookService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BookController {
    private final BookService service;
    public BookController(BookService service) { this.service = service; }

    public record BookRequest(@NotBlank String title, @NotBlank String author, @NotBlank String genre) {
        Book toBook() { return new Book(null, title, author, genre); }
    }

    @GetMapping("/books")
    public List<Book> getAll() { return service.findAll(); }

    @GetMapping("/books/{id}")
    public Book getById(@PathVariable Long id) {
        return service.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }

    @GetMapping("/books/search")
    public List<Book> search(@RequestParam String keyword) { return service.search(keyword); }

    @PostMapping("/books")
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@Valid @RequestBody BookRequest request) { return service.add(request.toBook()); }

    @PutMapping("/books/{id}")
    public Book update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        return service.update(id, request.toBook())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }

    @PatchMapping("/books/{id}")
    public Book patch(@PathVariable Long id, @RequestBody Map<String, String> changes) {
        if (changes.keySet().stream().anyMatch(k -> !List.of("title", "author", "genre").contains(k))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only title, author and genre can be updated");
        }
        return service.patch(id, changes)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }

    @DeleteMapping("/books/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!service.delete(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
    }
}
