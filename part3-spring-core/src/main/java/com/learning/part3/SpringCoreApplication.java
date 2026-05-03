package com.learning.part3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@SpringBootApplication
public class SpringCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringCoreApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(GreetingService greetingService) {
        return args -> System.out.println(greetingService.message());
    }

    @Service
    static class GreetingService {
        String message() {
            return "Part 3: Spring Core bean created by the container";
        }
    }
}
