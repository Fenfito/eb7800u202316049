package com.agroflow.irrigation.platform.u202316049.irrigation.infrastructure;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds initial stations only when the water station table is empty.
 *
 * @author Jefferson Morales
 */
@Component
public class WaterStationDataSeeder {
    private final WaterStationRepository stationRepository;

    public WaterStationDataSeeder(WaterStationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seed() {
        if (stationRepository.count() != 0) {
            return;
        }
        List<WaterStation> stations = List.of(
                WaterStation.create("AF-310001", "ICA01", new WaterVolume(new BigDecimal("75.00"), "M3")),
                WaterStation.create("AF-310002", "ICA02", new WaterVolume(new BigDecimal("95000.00"), "L")),
                WaterStation.create("AF-310003", "ICA03", new WaterVolume(new BigDecimal("0.00"), "M3")),
                WaterStation.create("AF-310004", "ICA04", new WaterVolume(new BigDecimal("42.75"), "M3"))
        );
        stations.forEach(stationRepository::save);
    }
}
