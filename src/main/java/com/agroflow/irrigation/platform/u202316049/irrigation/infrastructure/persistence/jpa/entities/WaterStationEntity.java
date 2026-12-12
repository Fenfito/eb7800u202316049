package com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for a water station.
 *
 * @author Jefferson Morales
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "water_stations")
public class WaterStationEntity extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "station_code", nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_volume_amount",
                    precision = 15, scale = 2, nullable = false)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_volume_unit",
                    length = 2, nullable = false))
    })
    private WaterVolumeEmbeddable availableVolume;

    @Column(name = "active_order_id")
    private Long activeOrderId;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;
}
