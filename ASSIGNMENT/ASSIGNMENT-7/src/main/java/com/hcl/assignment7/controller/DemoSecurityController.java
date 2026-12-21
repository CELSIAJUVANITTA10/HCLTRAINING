package com.hcl.assignment7.controller;

import com.hcl.assignment7.security.JwtService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoSecurityController {

    public record LoginRequest(@NotBlank String username, @NotBlank String password) {}

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public DemoSecurityController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @GetMapping("/public/health")
    public Map<String, String> publicHealth() {
        return Map.of("status", "UP", "access", "PUBLIC");
    }

    @PostMapping("/auth/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        String role = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .map(a -> a.startsWith("ROLE_") ? a.substring(5) : a)
                .orElse("STUDENT");
        String token = jwtService.generateToken(auth.getName(), role);
        return Map.of("token", token, "tokenType", "Bearer", "username", auth.getName(), "role", role);
    }

    @GetMapping("/student/profile")
    public Map<String, String> studentProfile(Authentication auth) {
        return Map.of("message", "Student profile access granted", "user", auth.getName());
    }

    @GetMapping("/admin/dashboard")
    public Map<String, String> adminDashboard(Authentication auth) {
        return Map.of("message", "Admin dashboard access granted", "user", auth.getName());
    }
}
