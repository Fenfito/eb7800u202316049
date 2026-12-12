package com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities.WaterStationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for water station persistence entities.
 *
 * @author Jefferson Morales
 */
public interface JpaWaterStationRepository extends JpaRepository<WaterStationEntity, Long> {
}
