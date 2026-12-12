package com.hcl.day24.scope;

import com.hcl.day24.notification.NotificationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class ScopeDemoRunner implements CommandLineRunner {
    private final NotificationService notificationService;
    private final ApplicationContext context;

    public ScopeDemoRunner(NotificationService notificationService, ApplicationContext context) {
        this.notificationService = notificationService;
        this.context = context;
    }

    @Override
    public void run(String... args) {
        System.out.println("\n========== NOTIFICATION DEMO ==========");
        notificationService.sendUsingPrimary("user@example.com", "Your order has been shipped.");
        notificationService.sendUsingQualifier("+919876543210", "Your OTP is 482913.");

        System.out.println("\n========== BEAN SCOPE DEMO ==========");
        SingletonTracker singleton1 = context.getBean(SingletonTracker.class);
        SingletonTracker singleton2 = context.getBean(SingletonTracker.class);
        System.out.println("Singleton #1 identity: " + System.identityHashCode(singleton1));
        System.out.println("Singleton #2 identity: " + System.identityHashCode(singleton2));
        System.out.println("Same singleton instance? " + (singleton1 == singleton2));

        PrototypeTracker prototype1 = context.getBean(PrototypeTracker.class);
        PrototypeTracker prototype2 = context.getBean(PrototypeTracker.class);
        System.out.println("Prototype #1 identity: " + System.identityHashCode(prototype1));
        System.out.println("Prototype #2 identity: " + System.identityHashCode(prototype2));
        System.out.println("Same prototype instance? " + (prototype1 == prototype2));
        System.out.println("=======================================\n");
    }
}
