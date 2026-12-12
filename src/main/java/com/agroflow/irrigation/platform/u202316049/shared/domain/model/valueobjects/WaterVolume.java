package com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Set;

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
            throw new IllegalArgumentException("Water volume amount exceeds maximum representable presicion DECIMAL(15,2)");
        }
        if (unit == null || !VALID_UNITS.contains(unit)) {
            throw new IllegalArgumentException("Water volume unit must be either 'M3' or 'L'");
        }
    }

    public boolean isPositive() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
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
