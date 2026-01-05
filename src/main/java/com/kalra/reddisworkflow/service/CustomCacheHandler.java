package com.kalra.reddisworkflow.service;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.cache.Cache;
import org.springframework.cache.interceptor.CacheErrorHandler;

@Slf4j
/**
 * Custom {@link CacheErrorHandler} that logs Redis cache errors
 * and allows the application to gracefully fallback to database access.
 */
public class CustomCacheHandler implements CacheErrorHandler {

    @Override
    public void handleCacheGetError(RuntimeException exception, Cache cache, Object key) {
        log.error("Error occurred while getting from cache: {}", key, exception);
    }

    @Override
    public void handleCachePutError(RuntimeException exception, Cache cache, Object key, @Nullable Object value) {
        log.error("Error occurred while putting to cache: {}", key, exception);
    }

    @Override
    public void handleCacheEvictError(RuntimeException exception, Cache cache, Object key) {
        log.error("Error occurred while evicting from cache: {}", key, exception);
    }

    @Override
    public void handleCacheClearError(RuntimeException exception, Cache cache) {
        log.error("Error occurred while clearing cache: {}", cache.getName(), exception);
    }
}
