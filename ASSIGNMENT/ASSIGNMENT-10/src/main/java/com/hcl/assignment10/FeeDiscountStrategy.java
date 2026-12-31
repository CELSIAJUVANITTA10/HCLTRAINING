package com.hcl.assignment10;

import java.math.BigDecimal;

public interface FeeDiscountStrategy {
    BigDecimal applyDiscount(BigDecimal baseFee);
}
