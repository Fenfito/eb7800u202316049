package com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.valueobjects.OrderStatus;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for a supply order.
 *
 * @author Jefferson Morales
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "supply_orders")
public class SupplyOrderEntity extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "station_id", nullable = false)
    private Long stationId;

    @Column(name = "farm_code", nullable = false, length = 6)
    private String farmCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_volume_amount",
                    precision = 15, scale = 2, nullable = false)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_volume_unit",
                    length = 2, nullable = false))
    })
    private WaterVolumeEmbeddable requestedVolume;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status", nullable = false, length = 10)
    private OrderStatus orderStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
