package com.hcl.day38.web;

import com.hcl.day38.payment.PaymentService;
import com.hcl.day38.payment.receipt.Receipt;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService) { this.paymentService = paymentService; }
    @PostMapping
    public Receipt pay(@RequestBody PaymentRequest request) {
        return paymentService.pay(request.provider(), request.amount(), request.reference());
    }
    public record PaymentRequest(String provider, BigDecimal amount, String reference) { }
}
