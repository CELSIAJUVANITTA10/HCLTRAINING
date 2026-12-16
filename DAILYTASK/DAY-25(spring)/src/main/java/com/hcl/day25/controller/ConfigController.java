package com.hcl.day25.controller;

import com.hcl.day25.config.AppSettings;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class ConfigController {

    private final AppSettings appSettings;
    private final Environment environment;

    public ConfigController(AppSettings appSettings, Environment environment) {
        this.appSettings = appSettings;
        this.environment = environment;
    }

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Day 25 Spring Boot configuration demo is running");
        response.put("activeProfiles", environment.getActiveProfiles());
        response.put("applicationName", appSettings.getApplicationName());
        response.put("supportEmail", appSettings.getSupportEmail());
        response.put("maxBookings", appSettings.getMaxBookings());
        return response;
    }

    @GetMapping("/api/settings")
    public AppSettings settings() {
        return appSettings;
    }
}
