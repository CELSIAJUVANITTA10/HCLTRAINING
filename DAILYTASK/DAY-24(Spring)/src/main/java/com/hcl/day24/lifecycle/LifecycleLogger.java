package com.hcl.day24.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LifecycleLogger {
    @PostConstruct
    public void onInitialize() {
        System.out.println("[LIFECYCLE] LifecycleLogger initialized (@PostConstruct)");
    }

    @PreDestroy
    public void onDestroy() {
        System.out.println("[LIFECYCLE] LifecycleLogger is being destroyed (@PreDestroy)");
    }
}
