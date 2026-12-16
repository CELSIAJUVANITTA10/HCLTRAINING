package com.hcl.day25;

import com.hcl.day25.config.AppSettings;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppSettings.class)
public class Day25Application {

    public static void main(String[] args) {
        SpringApplication.run(Day25Application.class, args);
    }
}
