package com.day35.refactoring.service;

import com.day35.refactoring.domain.*;
import java.math.BigDecimal;

public class ReceiptFormatter {
    public String format(Order order, BigDecimal subtotal, BigDecimal discount,
                         BigDecimal tax, BigDecimal shipping, BigDecimal total) {
        return "ORDER " + order.orderId() + "\n"
                + "CUSTOMER " + order.customer().name() + "\n"
                + "SUBTOTAL " + subtotal.toPlainString() + "\n"
                + "DISCOUNT " + discount.toPlainString() + "\n"
                + "TAX " + tax.toPlainString() + "\n"
                + "SHIPPING " + shipping.toPlainString() + "\n"
                + "TOTAL " + total.toPlainString();
    }
}
