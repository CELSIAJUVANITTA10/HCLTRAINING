package com.example.books.model;

import jakarta.validation.constraints.NotBlank;

public record Book(
        Long id,
        @NotBlank(message = "Title is required") String title,
        @NotBlank(message = "Author is required") String author,
        String ownerEmail
) {}
