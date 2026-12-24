package com.books;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BookApiMockMvcTest {

    @Autowired
    private MockMvc mockMvc;

    private static final String VALID_BOOK_JSON = """
            {
              "title": "Effective Java",
              "author": "Joshua Bloch",
              "isbn": "9780134685991",
              "publishedYear": 2018
            }
            """;

    private static final String INVALID_BOOK_JSON = """
            {
              "title": "",
              "author": "Joshua Bloch",
              "isbn": "invalid-isbn",
              "publishedYear": 1200
            }
            """;

    @Test
    void returns200_whenAuthenticatedUserListsBooks() throws Exception {
        mockMvc.perform(get("/api/books")
                        .with(httpBasic("user", "user123")))
                .andExpect(status().isOk());
    }

    @Test
    void returns201_whenAdminCreatesValidBook() throws Exception {
        mockMvc.perform(post("/api/books")
                        .with(httpBasic("admin", "admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BOOK_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Effective Java"));
    }

    @Test
    void returns400_whenAdminSubmitsInvalidBook() throws Exception {
        mockMvc.perform(post("/api/books")
                        .with(httpBasic("admin", "admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(INVALID_BOOK_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returns401_whenUnauthenticated() throws Exception {
        mockMvc.perform(get("/api/books"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.error").value("Unauthorized"));
    }

    @Test
    void returns403_whenUserAttemptsAdminEndpoint() throws Exception {
        mockMvc.perform(post("/api/books")
                        .with(httpBasic("user", "user123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BOOK_JSON))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.status").value(403))
                .andExpect(jsonPath("$.error").value("Forbidden"));
    }

    @Test
    void returns404_whenBookNotFound() throws Exception {
        mockMvc.perform(get("/api/books/99999")
                        .with(httpBasic("user", "user123")))
                .andExpect(status().isNotFound());
    }
}
