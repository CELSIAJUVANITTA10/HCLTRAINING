package com.hcl.day24.notification;

public interface NotificationSender {
    void send(String recipient, String message);
}
