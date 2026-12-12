package com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WaterVolumeTest {
    @Test
    void equalityIgnoresDecimalScale() {
        WaterVolume first = new WaterVolume(new BigDecimal("1.0"), "M3");
        WaterVolume second = new WaterVolume(new BigDecimal("1.00"), "M3");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void subtractReturnsRemainingVolume() {
        WaterVolume remaining = new WaterVolume(new BigDecimal("10.00"), "L")
                .subtract(new WaterVolume(new BigDecimal("2.50"), "L"));

        assertEquals(new BigDecimal("7.50"), remaining.amount());
        assertEquals("L", remaining.unit());
    }

    @Test
    void rejectsUnrepresentablePrecisionAndNegativeSubtraction() {
        assertThrows(IllegalArgumentException.class,
                () -> new WaterVolume(new BigDecimal("1.001"), "M3"));
        assertThrows(IllegalArgumentException.class,
                () -> new WaterVolume(new BigDecimal("1.00"), "M3")
                        .subtract(new WaterVolume(new BigDecimal("2.00"), "M3")));
        assertTrue(new WaterVolume(BigDecimal.ZERO, "M3").amount().signum() == 0);
    }
}
