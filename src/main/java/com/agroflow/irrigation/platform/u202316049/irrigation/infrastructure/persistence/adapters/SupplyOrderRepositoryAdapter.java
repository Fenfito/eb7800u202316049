package com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.adapters;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderEntity;
import com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.repositories.JpaSupplyOrderRepository;
import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;
import org.springframework.stereotype.Repository;

/**
 * Maps supply order aggregates to and from JPA entities.
 *
 * @author Jefferson Morales
 */
@Repository
public class SupplyOrderRepositoryAdapter implements SupplyOrderRepository {
    private final JpaSupplyOrderRepository jpaRepository;

    public SupplyOrderRepositoryAdapter(JpaSupplyOrderRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public SupplyOrder save(SupplyOrder order) {
        SupplyOrderEntity entity = new SupplyOrderEntity();
        entity.setStationId(order.getStationId());
        entity.setFarmCode(order.getFarmCode());
        entity.setRequestedVolume(new WaterVolumeEmbeddable(order.getRequestedVolume().amount(),
                order.getRequestedVolume().unit()));
        entity.setOrderStatus(order.getOrderStatus());
        entity.setRequestedAt(order.getRequestedAt());
        SupplyOrderEntity saved = jpaRepository.saveAndFlush(entity);
        return new SupplyOrder(saved.getId(), saved.getStationId(), saved.getFarmCode(),
                new WaterVolume(saved.getRequestedVolume().getAmount(), saved.getRequestedVolume().getUnit()),
                saved.getOrderStatus(), saved.getRequestedAt());
    }
}
