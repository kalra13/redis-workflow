package com.kalra.reddisworkflow.repo;

import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LegRepository extends ListCrudRepository<LegEntity, LegId> {

    Logger log = LoggerFactory.getLogger(LegRepository.class);

    default List<Integer> getLegs(String wellGuid) {
        log.info("Getting legs from DB");

        return findAllByWellGuid(wellGuid)
                .stream()
                .map(LegEntity::getLegId)
                .toList();
    }

    List<LegEntity> findAllByWellGuid(String wellGuid);

    void deleteAllByWellGuid(String wellGuid);

    @Modifying
    @Transactional
    default List<Integer> replaceAll(String wellGuid, List<Integer> legs) {
        deleteAllByWellGuid(wellGuid);

        return saveAll(legs.stream().map(e -> new LegEntity(wellGuid, e)).toList())
                        .stream().map(LegEntity::getLegId).toList();
    }
}
