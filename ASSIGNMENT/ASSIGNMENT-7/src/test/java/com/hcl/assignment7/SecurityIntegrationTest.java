package com.hcl.assignment7;

import com.hcl.assignment7.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private JwtService jwtService;

    @Test
    void publicLoginAndRoleBasedAccessControlFlow() throws Exception {
        // 1. Public endpoint -> 200
        mockMvc.perform(get("/api/public/health"))
                .andExpect(status().isOk());

        // 2. Protected endpoint without token -> 401
        mockMvc.perform(get("/api/student/profile"))
                .andExpect(status().isUnauthorized());

        // 3. Login as STUDENT -> 200 with JWT
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"student1\",\"password\":\"student123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.role").value("STUDENT"));

        String studentToken = jwtService.generateToken("student1", "STUDENT");
        String adminToken = jwtService.generateToken("admin", "ADMIN");

        // 4. STUDENT can access /api/student/profile (200) but not /api/admin/dashboard (403)
        mockMvc.perform(get("/api/student/profile").header("Authorization", "Bearer " + studentToken))
                .andExpect(status().isOk());
        mockMvc.perform(get("/api/admin/dashboard").header("Authorization", "Bearer " + studentToken))
                .andExpect(status().isForbidden());

        // 5. ADMIN can access both (200)
        mockMvc.perform(get("/api/admin/dashboard").header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk());
    }
}
