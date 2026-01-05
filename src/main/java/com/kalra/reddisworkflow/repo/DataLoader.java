package com.kalra.reddisworkflow.repo;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.stream.IntStream;

@Component
public class DataLoader {

    private final LegRepository repository;

    public DataLoader(LegRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    void loadData() {

        IntStream.range(1, 10)
                .forEach(e -> {
                    String wellGuid = "well-" + e;
                    IntStream.range(1, 100)
                            .forEach(i -> repository.save(new LegEntity(wellGuid, i)));
                });


    }

}
