package com.day35.refactoring.domain;

import java.math.BigDecimal;

public record ProcessingResult(boolean accepted, String receipt, BigDecimal total, String message) {}
