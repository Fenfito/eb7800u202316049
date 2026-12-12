package com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Set;

/**
 * Immutable water amount and its unit of measure.
 *
 * @author Jefferson Morales
 */
public record WaterVolume(BigDecimal amount, String unit) {
    private static final Set<String> VALID_UNITS = Set.of("M3", "L");
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public WaterVolume {
        if (amount == null) {
            throw new IllegalArgumentException("Water volume amount cannot be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Water volume amount cannot be negative");
        }
        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Water volume amount cannot have more than 2 decimal places");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("Water volume amount exceeds maximum representable precision DECIMAL(15,2)");
        }
        if (unit == null || !VALID_UNITS.contains(unit)) {
            throw new IllegalArgumentException("Water volume unit must be either 'M3' or 'L'");
        }
    }

    public boolean isPositive() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Subtracts a volume without converting units or allowing a negative result.
     *
     * @param other volume to subtract
     * @return the remaining volume
     */
    public WaterVolume subtract(WaterVolume other) {
        if (other == null) {
            throw new IllegalArgumentException("Water volume to subtract is required");
        }
        if (!unit.equals(other.unit)) {
            throw new IllegalArgumentException("Water volume units must match");
        }
        BigDecimal result = amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new IllegalArgumentException("Water volume cannot become negative");
        }
        return new WaterVolume(result, unit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WaterVolume that)) return false;
        return amount.compareTo(that.amount) == 0 && Objects.equals(this.unit, that.unit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
