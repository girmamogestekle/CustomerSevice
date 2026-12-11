package com.fraud.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

import java.util.Map;

@SpringBootApplication
@EntityScan(basePackages = "com.customer.domain.entities")
public class CustomerApplication {
    
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(CustomerApplication.class);
        app.setDefaultProperties(Map.of(
                "spring.application.name", "customer-application",
                "spring.h2.console.enabled", "true",
                "spring.h2.console.path", "/h2-console"));
        app.run(args);
    }
    
}