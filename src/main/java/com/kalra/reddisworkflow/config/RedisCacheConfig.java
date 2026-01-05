package com.kalra.reddisworkflow.config;

import com.kalra.reddisworkflow.service.CustomCacheHandler;
import org.springframework.cache.annotation.CachingConfigurer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.interceptor.CacheErrorHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;

import java.time.Duration;
import java.util.List;
import java.util.Set;


/**
 * Configures Spring Cache to use Redis.
 * <p>
 * Defines a single cache named {@link #CACHE_NAME} with a default TTL and JSON
 * value serialization via Jackson.
 * For background details see: https://docs.spring.io/spring-data/redis/reference/redis/redis-cache.html
 */
@Configuration
@EnableCaching
public class RedisCacheConfig implements CachingConfigurer  {

    private static final int CACHE_EXPIRY_MINUTES = 30;
    public static final String CACHE_NAME = "service-cache";

    /**
     * Builds a {@link RedisCacheManager} with default configuration:
     * - TTL: 30 minutes
     * - Value serialization: Jackson JSON
     */
    @Bean
    public RedisCacheManager redisCacheManager(RedisConnectionFactory connectionFactory) {

        RedisCacheConfiguration configuration = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(CACHE_EXPIRY_MINUTES))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(new JacksonJsonRedisSerializer<>(List.class)))
                .disableCachingNullValues();

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(configuration)
                .initialCacheNames(Set.of(CACHE_NAME))
                .build();
    }

    /**
     * Logs Redis cache errors while allowing the application to fallback to the database.
     */
    @Bean
    @Override
    public CacheErrorHandler errorHandler() {
        return new CustomCacheHandler();
    }

}
