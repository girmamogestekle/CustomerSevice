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
@EnableConfigurationProperties(PostgresProperties.class)
@Profile(value = "Production")
public class PostgresConfig {

    @Bean
    public DataSource dataSource(PostgresProperties postgresProperties){
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(postgresProperties.url());
        config.setUsername(postgresProperties.username());
        config.setPassword(postgresProperties.password());
        config.setDriverClassName("org.postgresql.Driver");
        return new HikariDataSource(config);
    }

    @Bean
    public HibernatePropertiesCustomizer hibernateProperties() {
        return properties -> {
            properties.put(AvailableSettings.HBM2DDL_AUTO, "update");
            properties.put(AvailableSettings.SHOW_SQL, false);
        };
    }

}