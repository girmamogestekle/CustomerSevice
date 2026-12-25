package com.customer.application.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.postgres")
public record PostgresProperties (
        String url,
        String username,
        String password
) {
    public PostgresProperties {
        if(url == null || url.isBlank()){
            throw new IllegalStateException("app.postgres.uri must be set");
        }
        if(username == null || username.isBlank()){
            throw new IllegalStateException("app.postgres.username must be set");
        }
        if(password == null || password.isBlank()){
            throw new IllegalStateException("app.postgres.password must be set");
        }
    }
}
