package com.hcl.assignment9;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class LoggingAndCorrelationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void validRequestPropagatesCorrelationId() throws Exception {
        mockMvc.perform(get("/api/fees/calculate")
                        .param("amount", "500")
                        .param("parentEmail", "parent@example.com")
                        .header("X-Correlation-Id", "req-9001"))
                .andExpect(status().isOk())
                .andExpect(header().string("X-Correlation-Id", "req-9001"))
                .andExpect(jsonPath("$.status").value("OK"));
    }

    @Test
    void validationFailureReturns400AndServiceFailureReturns500() throws Exception {
        mockMvc.perform(get("/api/fees/calculate").param("amount", "-10"))
                .andExpect(status().isBadRequest());

        mockMvc.perform(get("/api/fees/calculate").param("amount", "2000000"))
                .andExpect(status().isInternalServerError());
    }

    @Test
    void logMaskerMasksSensitiveEmail() {
        assertEquals("p***@example.com", LogMasker.maskEmail("parent@example.com"));
        assertEquals("***", LogMasker.maskEmail(null));
    }
}
