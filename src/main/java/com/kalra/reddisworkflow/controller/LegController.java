package com.kalra.reddisworkflow.controller;

import com.kalra.reddisworkflow.service.LegService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.IntStream;

/**
 * REST controller exposing endpoints to read and update legs for a given well GUID.
 * <p>
 * This controller delegates to {@link com.kalra.reddisworkflow.service.LegService}
 * which is backed by a Redis cache via Spring Cache.
 */
@RestController
public class LegController {

    private final LegService service;

    int i = 2;

    public LegController(LegService service) {
        this.service = service;
    }

    /**
     * Updates the legs list for the provided well GUID and refreshes the cache.
     *
     * @param a well GUID
     * @return the updated list of legs persisted to DB and cached in Redis
     */
    @GetMapping("/update")
    public List<Integer> updateLegs(@RequestParam String a) {

        List<Integer> list = IntStream.range(1, i).boxed().toList();
        i++;
        return service.updateCache(a, list);
    }

    /**
     * Gets legs for the provided well GUID. Results are cached in Redis.
     *
     * @param a well GUID
     * @return list of legs
     */
    @GetMapping("/get")
    public List<Integer> getLegs(@RequestParam String a) {
        return service.getLegs(a);

    }
}
