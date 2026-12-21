package com.hcl.day31;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
class AuthFlowIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;

    private JsonNode login() throws Exception {
        String body = mvc.perform(post("/auth/login").contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"user\",\"password\":\"user123\"}"))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        return mapper.readTree(body);
    }

    @Test
    void refreshIssuesNewAccessTokenAndRotatesRefreshToken() throws Exception {
        JsonNode first = login();
        String oldAccess = first.get("accessToken").asText();
        String oldRefresh = first.get("refreshToken").asText();

        JsonNode second = mapper.readTree(mvc.perform(post("/auth/refresh")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(java.util.Map.of("refreshToken", oldRefresh))))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString());

        org.junit.jupiter.api.Assertions.assertNotEquals(oldAccess, second.get("accessToken").asText());
        org.junit.jupiter.api.Assertions.assertNotEquals(oldRefresh, second.get("refreshToken").asText());

        mvc.perform(get("/api/me").header("Authorization", "Bearer " + second.get("accessToken").asText()))
                .andExpect(status().isOk()).andExpect(jsonPath("$.username").value("user"));

        mvc.perform(post("/auth/refresh").contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(java.util.Map.of("refreshToken", oldRefresh))))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void tamperedAccessTokenIsRejected() throws Exception {
        String access = login().get("accessToken").asText();
        String tampered = access.substring(0, access.length() - 2) + "xx";
        mvc.perform(get("/api/me").header("Authorization", "Bearer " + tampered))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401));
    }

    @Test
    void logoutRevokesRefreshToken() throws Exception {
        String refresh = login().get("refreshToken").asText();
        mvc.perform(post("/auth/logout").contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(java.util.Map.of("refreshToken", refresh))))
                .andExpect(status().isOk());
        mvc.perform(post("/auth/refresh").contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(java.util.Map.of("refreshToken", refresh))))
                .andExpect(status().isUnauthorized());
    }
}
