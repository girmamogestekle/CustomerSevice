package com.customer.application.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.server.ConfigurableWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServerConfig implements WebServerFactoryCustomizer<ConfigurableWebServerFactory> {

    private final int port;

    public ServerConfig(@Value("${SERVER_PORT:8082}") int port) {
        this.port = port;
    }

    public void customize(ConfigurableWebServerFactory factory){
        factory.setPort(port);
    }

}
