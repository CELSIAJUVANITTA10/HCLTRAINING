package com.hcl.assignment8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeCalculatorTest {

    private GradeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
    }

    @ParameterizedTest(name = "marks={0} -> grade={1}")
    @DisplayName("Calculates grades accurately at boundary marks (0, 49, 50, 74, 75, 100)")
    @CsvSource({
            "0,   F",
            "49,  F",
            "50,  B",
            "74,  B",
            "75,  A",
            "100, A"
    })
    void calculateGrade_boundaryMarks_returnsExpectedGrade(int marks, String expectedGrade) {
        assertEquals(expectedGrade, calculator.calculateGrade(marks));
    }

    @ParameterizedTest(name = "invalid marks={0}")
    @DisplayName("Throws IllegalArgumentException for out-of-range marks")
    @ValueSource(ints = {-1, 101})
    void calculateGrade_outOfRange_throwsException(int invalidMarks) {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrade(invalidMarks));
    }
}
