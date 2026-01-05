package com.kalra.reddisworkflow.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConfiguration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;


@Configuration
public class RedisConfig {

    private final String host;
    private final int port;

    public RedisConfig(@Value("${REDIS_HOST:localhost}") String host,
                       @Value("${REDIS_PORT:6379}") int port) {
        this.host = host;
        this.port = port;
    }


    @Bean
    public RedisConnectionFactory redisConnectionFactory() {
        RedisConfiguration configuration = new RedisStandaloneConfiguration(host, port);
        return new LettuceConnectionFactory(configuration);
    }

}
