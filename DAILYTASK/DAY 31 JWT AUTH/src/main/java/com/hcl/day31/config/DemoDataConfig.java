package com.hcl.day31.config;

import com.hcl.day31.user.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DemoDataConfig {
    @Bean
    CommandLineRunner seedUsers(AppUserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.findByUsername("user").isEmpty())
                users.save(new AppUser("user", encoder.encode("user123"), "USER"));
            if (users.findByUsername("admin").isEmpty())
                users.save(new AppUser("admin", encoder.encode("admin123"), "ADMIN"));
        };
    }
}
