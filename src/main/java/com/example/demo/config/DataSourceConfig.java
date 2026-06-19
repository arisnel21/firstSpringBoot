package com.example.demo.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource dataSource() {

        HikariDataSource ds = new HikariDataSource();

        ds.setJdbcUrl(
            "jdbc:mysql://localhost:3306/empleados"
        );

        ds.setUsername("root");

        ds.setPassword("Arisnel22.");

        ds.setDriverClassName(
            "com.mysql.cj.jdbc.Driver"
        );

        return ds;
    }
}