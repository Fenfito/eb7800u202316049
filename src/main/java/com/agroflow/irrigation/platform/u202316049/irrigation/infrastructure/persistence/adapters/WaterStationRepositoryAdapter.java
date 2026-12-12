package com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.adapters;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities.WaterStationEntity;
import com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.repositories.JpaWaterStationRepository;
import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.data.domain.Sort;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Maps water station aggregates to and from JPA entities.
 *
 * @author Jefferson Morales
 */
@Repository
public class WaterStationRepositoryAdapter implements WaterStationRepository {
    private final JpaWaterStationRepository jpaRepository;

    public WaterStationRepositoryAdapter(JpaWaterStationRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<WaterStation> findAll() {
        return jpaRepository.findAll(Sort.by("id")).stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<WaterStation> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public WaterStation save(WaterStation station) {
        WaterStationEntity entity;
        if (station.getId() == null) {
            entity = new WaterStationEntity();
        } else {
            entity = jpaRepository.findById(station.getId())
                    .orElseThrow(() -> new OptimisticLockingFailureException("Water station no longer exists"));
            if (!entity.getVersion().equals(station.getVersion())) {
                throw new ObjectOptimisticLockingFailureException(WaterStationEntity.class, station.getId());
            }
        }
        entity.setStationCode(station.getStationCode());
        entity.setLocationCode(station.getLocationCode());
        entity.setAvailableVolume(new WaterVolumeEmbeddable(station.getAvailableVolume().amount(),
                station.getAvailableVolume().unit()));
        entity.setActiveOrderId(station.getActiveOrderId());
        return toDomain(jpaRepository.saveAndFlush(entity));
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    private WaterStation toDomain(WaterStationEntity entity) {
        WaterVolume volume = new WaterVolume(entity.getAvailableVolume().getAmount(),
                entity.getAvailableVolume().getUnit());
        return new WaterStation(entity.getId(), entity.getStationCode(), entity.getLocationCode(),
                volume, entity.getActiveOrderId(), entity.getVersion());
    }
}
