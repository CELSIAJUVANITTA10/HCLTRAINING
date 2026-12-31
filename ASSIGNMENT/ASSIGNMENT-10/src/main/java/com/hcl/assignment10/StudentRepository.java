package com.hcl.assignment10;

import java.math.BigDecimal;

public interface StudentRepository {
    void save(String name, String email, BigDecimal finalFee);
}
