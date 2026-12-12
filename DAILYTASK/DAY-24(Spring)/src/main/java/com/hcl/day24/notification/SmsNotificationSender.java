package com.hcl.day24.notification;

import org.springframework.stereotype.Component;

@Component("smsNotificationSender")
public class SmsNotificationSender implements NotificationSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[SMS] To: " + recipient + " | Message: " + message);
    }
}
