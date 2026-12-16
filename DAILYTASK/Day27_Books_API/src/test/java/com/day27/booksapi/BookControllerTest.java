package com.day27.booksapi;

import com.day27.booksapi.model.Book;
import com.day27.booksapi.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BookControllerTest {
    @Autowired MockMvc mockMvc;
    @Autowired BookService service;

    @BeforeEach
    void clearBooks() {
        service.findAll().forEach(book -> service.delete(book.getId()));
    }

    @Test
    void createReturns201AndLocation() throws Exception {
        mockMvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Clean Code\",\"author\":\"Robert Martin\",\"genre\":\"Technology\",\"price\":650.0}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", containsString("/api/books/")))
            .andExpect(jsonPath("$.title").value("Clean Code"));
    }

    @Test
    void deleteReturns204() throws Exception {
        Book saved = service.create(new Book(null, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 500));
        mockMvc.perform(delete("/api/books/{id}", saved.getId())).andExpect(status().isNoContent());
    }

    @Test
    void searchFiltersByAuthor() throws Exception {
        service.create(new Book(null, "Clean Code", "Robert Martin", "Technology", 650));
        service.create(new Book(null, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 500));
        mockMvc.perform(get("/api/books/search").param("author", "robert"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].title").value("Clean Code"));
    }
}
