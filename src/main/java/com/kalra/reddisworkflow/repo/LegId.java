package com.kalra.reddisworkflow.repo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Composite key for {@link LegEntity} consisting of well GUID and leg ID.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LegId implements Serializable {

    private String wellGuid;

    private int legId;
}
