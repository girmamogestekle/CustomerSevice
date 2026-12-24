package com.customer.application.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.hibernate.cfg.AvailableSettings;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

@Configuration
@EnableConfigurationProperties(H2Properties.class)
@Profile(value = "Local")
public class H2Config {

    @Bean
    public DataSource dataSource(H2Properties h2Properties) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(h2Properties.url());
        config.setUsername(h2Properties.username());
        config.setPassword(h2Properties.password());
        config.setDriverClassName("org.h2.Driver");
        return new HikariDataSource(config);
    }

    @Bean
    public HibernatePropertiesCustomizer hibernateProperties() {
        return properties -> {
            properties.put(AvailableSettings.HBM2DDL_AUTO, "create-drop"); // fresh tables at every start
            properties.put(AvailableSettings.FORMAT_SQL, true);
        };
    }

}
