package com.day35.refactoring.domain;

import java.math.BigDecimal;

public record OrderItem(String name, int quantity, BigDecimal unitPrice) {}
