package com.rrayco.producto_service.config;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.config.AbstractR2dbcConfiguration;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@Configuration
@EnableR2dbcRepositories(basePackages = "com.rrayco.producto.repository")
public class DatabaseConfig extends AbstractR2dbcConfiguration {
    private final ConnectionFactory connectionFactory;

    public DatabaseConfig(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    @Bean
    public ConnectionFactory connectionFactory() {
        return connectionFactory;
    }

}
