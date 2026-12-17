package com.day27.booksapi.controller;

import com.day27.booksapi.model.Author;
import com.day27.booksapi.model.Book;
import com.day27.booksapi.service.AuthorService;
import com.day27.booksapi.service.BookService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;
    private final BookService bookService;

    public AuthorController(
            AuthorService authorService,
            BookService bookService) {

        this.authorService = authorService;
        this.bookService = bookService;
    }

    @GetMapping("/{id}/books")
    public ResponseEntity<List<Book>> getAuthorBooks(
            @PathVariable Long id) {

        Author author = authorService.findById(id);

        if (author == null) {
            return ResponseEntity.notFound().build();
        }

        List<Book> books = bookService.findByAuthor(author.getName());

        return ResponseEntity.ok(books);
    }
}