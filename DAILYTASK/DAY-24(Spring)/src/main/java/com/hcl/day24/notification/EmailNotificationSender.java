package com.hcl.day24.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("emailNotificationSender")
@Primary
public class EmailNotificationSender implements NotificationSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[EMAIL] To: " + recipient + " | Message: " + message);
    }
}
