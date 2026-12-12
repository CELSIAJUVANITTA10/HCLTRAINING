package com.hcl.day24.scope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeTracker {
    public PrototypeTracker() {
        System.out.println("[PROTOTYPE] Constructor called");
    }

    @PostConstruct
    public void initialize() {
        System.out.println("[PROTOTYPE] Initialized");
    }

    @PreDestroy
    public void destroy() {
        // Spring does not call this for prototype-scoped beans automatically.
        System.out.println("[PROTOTYPE] Destroy callback (not called automatically by Spring)");
    }
}
