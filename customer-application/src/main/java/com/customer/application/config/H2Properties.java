package com.customer.application.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.h2")
public record H2Properties(
        String url,
        String username,
        String password
) {
    public H2Properties {
        if(url == null || url.isBlank()){
            throw new IllegalStateException("app.h2.url must be set");
        }
        if(username == null || username.isBlank()){
            username = "sa";
        }
        if(password == null || password.isBlank()){
            password = "";
        }
    }
}
