package com.kalra.reddisworkflow.repo;

import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for CRUD operations on {@link LegEntity} and convenience methods
 * used by the caching demo.
 */
@Repository
public interface LegRepository extends ListCrudRepository<LegEntity, LegId> {

    Logger log = LoggerFactory.getLogger(LegRepository.class);

    /**
     * Fetches leg IDs for a well from the database.
     * @param wellGuid well GUID
     * @return list of leg IDs
     */
    default List<Integer> getLegs(String wellGuid) {
        log.info("Getting legs from DB");

        return findAllByWellGuid(wellGuid)
                .stream()
                .map(LegEntity::getLegId)
                .toList();
    }

    /** Find all entities for the provided well GUID. */
    List<LegEntity> findAllByWellGuid(String wellGuid);

    /** Delete all entities for the provided well GUID. */
    void deleteAllByWellGuid(String wellGuid);

    /**
     * Replaces all legs for the given well GUID with the provided list.
     * @return the stored leg IDs
     */
    @Modifying
    @Transactional
    default List<Integer> replaceAll(String wellGuid, List<Integer> legs) {
        deleteAllByWellGuid(wellGuid);

        return saveAll(legs.stream().map(e -> new LegEntity(wellGuid, e)).toList())
                        .stream().map(LegEntity::getLegId).toList();
    }
}
