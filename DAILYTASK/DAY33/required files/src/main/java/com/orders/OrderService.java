package com.orders;

import java.math.BigDecimal;

public class OrderService {

    private final OrderRepository orderRepository;
    private final NotificationSender notificationSender;

    public OrderService(OrderRepository orderRepository, NotificationSender notificationSender) {
        this.orderRepository = orderRepository;
        this.notificationSender = notificationSender;
    }

    public Order placeOrder(String customerEmail, BigDecimal amount) {
        if (customerEmail == null || customerEmail.isBlank()) {
            throw new IllegalArgumentException("Customer email is required");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Order amount must be positive");
        }

        Order toSave = new Order(null, customerEmail.trim(), amount, "CREATED");
        Order saved = orderRepository.save(toSave);
        notificationSender.sendOrderConfirmation(saved.getCustomerEmail(), saved.getId());
        return saved;
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }
}
