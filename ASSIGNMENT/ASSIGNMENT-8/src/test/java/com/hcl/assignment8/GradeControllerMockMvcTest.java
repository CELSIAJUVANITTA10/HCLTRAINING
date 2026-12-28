package com.hcl.assignment8;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GradeController.class)
@Import(GradeCalculator.class)
class GradeControllerMockMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getGrade_validMarks_returns200AndGradeJson() throws Exception {
        mockMvc.perform(get("/api/grades/75"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.marks").value(75))
                .andExpect(jsonPath("$.grade").value("A"));
    }

    @Test
    void getGrade_invalidMarks_returns400AndErrorJson() throws Exception {
        mockMvc.perform(get("/api/grades/105"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Marks must be between 0 and 100"));
    }
}
