package com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;
import java.util.Optional;

/**
 * Domain-facing persistence contract for water stations.
 *
 * @author Jefferson Morales
 */
public interface WaterStationRepository {
    List<WaterStation> findAll();

    Optional<WaterStation> findById(Long id);

    WaterStation save(WaterStation station);

    long count();
}
