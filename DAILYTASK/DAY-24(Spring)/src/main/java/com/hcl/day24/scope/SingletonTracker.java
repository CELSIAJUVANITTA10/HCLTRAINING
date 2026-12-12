package com.hcl.day24.scope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class SingletonTracker {
    public SingletonTracker() {
        System.out.println("[SINGLETON] Constructor called");
    }

    @PostConstruct
    public void initialize() {
        System.out.println("[SINGLETON] Initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("[SINGLETON] Destroy callback called");
    }
}
