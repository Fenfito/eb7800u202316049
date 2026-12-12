package com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure.persistence.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Persistence representation for the shared water volume value object.
 *
 * @author Jefferson Morales
 */
@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class WaterVolumeEmbeddable {
    @Column(name = "amount", precision = 15, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "unit", length = 2, nullable = false)
    private String unit;

    public WaterVolumeEmbeddable(BigDecimal amount, String unit) {
        this.amount = amount;
        this.unit = unit;
    }
}
