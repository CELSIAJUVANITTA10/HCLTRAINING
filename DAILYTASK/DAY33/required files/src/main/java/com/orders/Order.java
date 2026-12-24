package com.orders;

import java.math.BigDecimal;

public class Order {

    private final Long id;
    private final String customerEmail;
    private final BigDecimal amount;
    private final String status;

    public Order(Long id, String customerEmail, BigDecimal amount, String status) {
        this.id = id;
        this.customerEmail = customerEmail;
        this.amount = amount;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }
}
