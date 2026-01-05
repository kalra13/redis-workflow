package com.kalra.reddisworkflow.service;

import com.kalra.reddisworkflow.repo.LegRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.kalra.reddisworkflow.config.RedisCacheConfig.CACHE_NAME;

@Slf4j
@Service
public class LegService {

    private final LegRepository repository;

    public LegService(LegRepository repository) {
        this.repository = repository;
    }


    @Cacheable(value = CACHE_NAME, key = "#wellGuid")
    public List<Integer> getLegs(String wellGuid) {

        return repository.getLegs(wellGuid);
    }

    @CachePut(value = CACHE_NAME, key = "#wellGuid")
    public List<Integer> updateCache(String wellGuid, List<Integer> legs) {
        log.info("Updating cache for wellGuid: {}", wellGuid);

        return repository.replaceAll(wellGuid, legs);
    }
}
