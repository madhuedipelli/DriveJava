package com.learning.part8;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
public class ConfigurationManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConfigurationManagementApplication.class, args);
    }

    @RestController
    static class ConfigController {
        private final AppProperties appProperties;

        ConfigController(AppProperties appProperties) {
            this.appProperties = appProperties;
        }

        @GetMapping("/config")
        String config() {
            return appProperties.message();
        }
    }
}

@ConfigurationProperties(prefix = "app")
record AppProperties(String message) {
}
