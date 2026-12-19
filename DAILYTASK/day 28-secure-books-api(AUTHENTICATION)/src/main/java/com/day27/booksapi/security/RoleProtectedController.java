package com.day27.booksapi.security;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class RoleProtectedController {
    @GetMapping("/api/user/profile")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public Map<String, String> userProfile() {
        return Map.of("message", "Authenticated USER or ADMIN can access this endpoint");
    }

    @GetMapping("/api/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, String> adminDashboard() {
        return Map.of("message", "Welcome to the ADMIN dashboard");
    }
}
