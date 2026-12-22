package com.hcl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FeeCalculatorTest {

    private final FeeCalculator feeCalculator = new FeeCalculator();

    @ParameterizedTest
    @CsvSource({
            "0.01, 1.00",
            "10.00, 1.00",
            "50.00, 1.00",
            "100.00, 2.00",
            "125.50, 2.51",
            "1000.00, 20.00",
            "2500.00, 50.00",
            "3000.00, 50.00"
    })
    void calculateFee_returnsExpectedFee(String amount, String expectedFee) {
        BigDecimal actual = feeCalculator.calculateFee(new BigDecimal(amount));

        assertEquals(new BigDecimal(expectedFee), actual);
    }

    @Test
    void calculateFee_throwsExceptionForNullAmount() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> feeCalculator.calculateFee(null)
        );

        assertEquals("Amount cannot be null", exception.getMessage());
    }

    @Test
    void calculateFee_throwsExceptionForNegativeAmount() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> feeCalculator.calculateFee(new BigDecimal("-100"))
        );

        assertEquals("Amount cannot be negative", exception.getMessage());
    }
}
