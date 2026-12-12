package com.agroflow.irrigation.platform.u202316049.irrigation.application.services;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories.WaterStationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Handles read-only water station queries.
 *
 * @author Jefferson Morales
 */
@Service
public class WaterStationQueryService {
    private final WaterStationRepository stationRepository;

    public WaterStationQueryService(WaterStationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    /**
     * Returns all water stations.
     *
     * @return all stations in the irrigation bounded context
     */
    @Transactional(readOnly = true)
    public List<WaterStation> findAll() {
        return stationRepository.findAll();
    }
}
