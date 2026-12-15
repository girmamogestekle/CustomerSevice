package com.customer.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class CustomerApplication {

    public static void main(String[] args){
        SpringApplication app = new SpringApplication(CustomerApplication.class);
        app.setDefaultProperties(Map.of(
                "spring.application.name", "customer-application"));
        app.run(args);
    }
}
