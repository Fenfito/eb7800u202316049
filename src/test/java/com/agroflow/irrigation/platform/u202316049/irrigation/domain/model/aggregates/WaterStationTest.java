package com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.valueobjects.StationStatus;
import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WaterStationTest {
    @Test
    void reservationSubtractsVolumeAndOccupiesTheDispatchPoint() {
        WaterStation station = WaterStation.create("AF-123456", "ICA",
                new WaterVolume(new BigDecimal("10.00"), "M3"));

        station.reserve(42L, new WaterVolume(new BigDecimal("3.00"), "M3"));

        assertEquals(new BigDecimal("7.00"), station.getAvailableVolume().amount());
        assertEquals(42L, station.getActiveOrderId());
        assertEquals(StationStatus.UNAVAILABLE, station.getStationStatus());
        assertFalse(station.isEligibleForSupply());
    }

    @Test
    void aStationWithVolumeAndNoActiveOrderIsAvailable() {
        WaterStation station = WaterStation.create("AF-123456", "ICA",
                new WaterVolume(new BigDecimal("0.01"), "M3"));

        assertEquals(StationStatus.AVAILABLE, station.getStationStatus());
        assertTrue(station.isEligibleForSupply());
    }
}
