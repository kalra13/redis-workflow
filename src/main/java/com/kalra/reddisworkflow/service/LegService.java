package com.kalra.reddisworkflow.service;

import com.kalra.reddisworkflow.repo.LegRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.kalra.reddisworkflow.config.RedisCacheConfig.CACHE_NAME;

/**
 * Business service for reading and writing legs for a well GUID.
 * <p>
 * Demonstrates Spring Cache annotations backed by Redis.
 */
@Slf4j
@Service
public class LegService {

    private final LegRepository repository;

    public LegService(LegRepository repository) {
        this.repository = repository;
    }


    /**
     * Returns legs for the given well GUID. On first call, loads from DB and caches
     * the result in Redis. Subsequent calls are served from cache until TTL expires
     * or cache is updated.
     *
     * @param wellGuid well GUID
     * @return list of legs
     */
    @Cacheable(value = CACHE_NAME, key = "#wellGuid")
    public List<Integer> getLegs(String wellGuid) {

        return repository.getLegs(wellGuid);
    }

    /**
     * Replaces legs for the given well GUID in the database and updates the Redis cache entry.
     *
     * @param wellGuid well GUID
     * @param legs new legs list
     * @return the persisted list
     */
    @CachePut(value = CACHE_NAME, key = "#wellGuid")
    public List<Integer> updateCache(String wellGuid, List<Integer> legs) {
        log.info("Updating cache for wellGuid: {}", wellGuid);

        return repository.replaceAll(wellGuid, legs);
    }
}
