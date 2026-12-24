package com.books;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record BookRequest(
        @NotBlank(message = "Title is required") String title,
        @NotBlank(message = "Author is required") String author,
        @ValidIsbn String isbn,
        @Min(value = 1450, message = "Published year must be >= 1450") int publishedYear
) {}
