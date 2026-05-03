package com.learning.part9;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class TestingApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestingApplication.class, args);
    }

    @Service
    static class HealthMessageService {
        String message() {
            return "Part 9: testing module is running";
        }
    }

    @RestController
    static class HealthController {
        private final HealthMessageService healthMessageService;

        HealthController(HealthMessageService healthMessageService) {
            this.healthMessageService = healthMessageService;
        }

        @GetMapping("/health-message")
        String healthMessage() {
            return healthMessageService.message();
        }
    }
}
