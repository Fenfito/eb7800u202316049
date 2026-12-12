package com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for supply order persistence entities.
 *
 * @author Jefferson Morales
 */
public interface JpaSupplyOrderRepository extends JpaRepository<SupplyOrderEntity, Long> {
}
