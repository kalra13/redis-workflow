package com.kalra.reddisworkflow.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConfiguration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;


/**
 * Configures Redis connectivity for the application.
 * <p>
 * Uses Lettuce client with host and port resolved from environment variables
 * {@code REDIS_HOST} and {@code REDIS_PORT} (defaults: {@code localhost:6379}).
 */
@Configuration
public class RedisConfig {

    private final String host;
    private final int port;

    public RedisConfig(@Value("${REDIS_HOST:localhost}") String host,
                       @Value("${REDIS_PORT:6379}") int port) {
        this.host = host;
        this.port = port;
    }


    /**
     * Creates a {@link RedisConnectionFactory} backed by Lettuce.
     *
     * @return a connection factory for Redis
     */
    @Bean
    public RedisConnectionFactory redisConnectionFactory() {
        RedisConfiguration configuration = new RedisStandaloneConfiguration(host, port);
        return new LettuceConnectionFactory(configuration);
    }

}
