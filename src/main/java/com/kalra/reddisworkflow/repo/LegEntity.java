package com.kalra.reddisworkflow.repo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * JPA entity representing a leg entry for a specific well.
 * The composite key is defined by {@link LegId} (wellGuid + legId).
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "legs")
@IdClass(LegId.class)
public class LegEntity {

    @Id
    private String wellGuid;

    @Id
    private int legId;

}
