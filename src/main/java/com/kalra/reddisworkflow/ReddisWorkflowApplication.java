package com.kalra.reddisworkflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application entry point for the Redis Workflow demo.
 * <p>
 * This Spring Boot application demonstrates integrating Redis as a cache
 * layer with Spring's caching abstraction. See {@link com.kalra.reddisworkflow.config.RedisCacheConfig}
 * and {@link com.kalra.reddisworkflow.config.RedisConfig} for cache configuration
 * and Redis connection details.
 */
@SpringBootApplication
public class ReddisWorkflowApplication {

    /**
     * Boots the Spring application.
     *
     * @param args CLI args
     */
    public static void main(String[] args) {
        SpringApplication.run(ReddisWorkflowApplication.class, args);
    }

}
