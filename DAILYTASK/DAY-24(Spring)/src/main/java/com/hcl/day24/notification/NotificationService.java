package com.hcl.day24.notification;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final NotificationSender defaultSender;
    private final NotificationSender smsSender;

    // @Primary selects Email; @Qualifier explicitly selects SMS.
    public NotificationService(
            NotificationSender defaultSender,
            @Qualifier("smsNotificationSender") NotificationSender smsSender) {
        this.defaultSender = defaultSender;
        this.smsSender = smsSender;
    }

    public void sendUsingPrimary(String recipient, String message) {
        System.out.println("Using @Primary implementation:");
        defaultSender.send(recipient, message);
    }

    public void sendUsingQualifier(String recipient, String message) {
        System.out.println("Using @Qualifier implementation:");
        smsSender.send(recipient, message);
    }
}
