package com.books;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedUsers(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("user").isEmpty()) {
                userRepository.save(new AppUser("user", passwordEncoder.encode("user123"), Role.USER));
            }
            if (userRepository.findByUsername("admin").isEmpty()) {
                userRepository.save(new AppUser("admin", passwordEncoder.encode("admin123"), Role.ADMIN));
            }
        };
    }
}
