package com.orders;

public interface NotificationSender {
    void sendOrderConfirmation(String customerEmail, Long orderId);
}
