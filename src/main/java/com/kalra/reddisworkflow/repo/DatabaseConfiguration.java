package com.kalra.reddisworkflow.repo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;



@Configuration
public class DatabaseConfiguration {

    private final String username;
    private final String password;
    private final String url;

    public DatabaseConfiguration(@Value("${DB_URL:jdbc:mysql://localhost:3306/db?createDatabaseIfNotExist=true}") String url,
                                 @Value("${DB_USER:root}")String username,
                                 @Value("${DB_PW:root}")String password) {
        this.username = username;
        this.password = password;
        this.url = url;
    }

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;
    }


    @Bean
    public HibernatePropertiesCustomizer hibernateCustomizer() {
        return (hibernateProperties) -> {
            hibernateProperties.put("hibernate.hbm2ddl.auto", "create-drop");
        };
    }
}


