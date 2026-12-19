package com.day27.booksapi.security;

import com.day27.booksapi.repository.AppUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiSecurityTests {
    @Autowired MockMvc mvc;
    @Autowired AppUserRepository users;
    @Autowired PasswordEncoder encoder;

    @Test
    void userPasswordsAreStoredAsBCryptHashes() {
        var user = users.findByUsername("user").orElseThrow();
        org.junit.jupiter.api.Assertions.assertNotEquals("User@123", user.getPassword());
        org.junit.jupiter.api.Assertions.assertTrue(encoder.matches("User@123", user.getPassword()));
    }

    @Test
    void anonymousRequestGetsJson401() throws Exception {
        mvc.perform(get("/api/books"))
            .andExpect(status().isUnauthorized())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.status").value(401));
    }

    @Test
    void userCanReadBooksButCannotCreateBook() throws Exception {
        mvc.perform(get("/api/books").with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("user", "User@123")))
            .andExpect(status().isOk());
        mvc.perform(post("/api/books")
                .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("user", "User@123"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Test\",\"author\":\"Tester\",\"genre\":\"Test\"}"))
            .andExpect(status().isForbidden())
            .andExpect(jsonPath("$.status").value(403));
    }

    @Test
    void adminCanCreateBook() throws Exception {
        mvc.perform(post("/api/books")
                .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("admin", "Admin@123"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Security in Action\",\"author\":\"Laurentiu Spilca\",\"genre\":\"Programming\"}"))
            .andExpect(status().isCreated());
    }

    @Test
    void methodSecurityProtectsAdminEndpoint() throws Exception {
        mvc.perform(get("/api/admin/dashboard")
                .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("user", "User@123")))
            .andExpect(status().isForbidden());
    }
}
