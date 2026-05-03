package com.learning.part10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class MicroservicesArchitectureApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroservicesArchitectureApplication.class, args);
    }

    @RestController
    static class ServiceInfoController {
        @GetMapping("/service-info")
        String info() {
            return "Part 10: microservices starter service is running";
        }
    }
}
