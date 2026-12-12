package com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.valueobjects.StationStatus;
import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

import java.util.regex.Pattern;

/**
 * Aggregate root that controls the water reservations and dispatch point of a station.
 *
 * @author Jefferson Morales
 */
@Getter
public class WaterStation {
    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("^AF-\\d{6}$");

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;
    private final Long version;

    /**
     * Creates a station from its persisted state.
     *
     * @param id station identifier
     * @param stationCode unique station code
     * @param locationCode station location
     * @param availableVolume volume available for reservations
     * @param activeOrderId currently occupying order, if any
     * @param version persistence version retained for optimistic locking
     */
    public WaterStation(Long id, String stationCode, String locationCode, WaterVolume availableVolume,
                        Long activeOrderId, Long version) {
        if (stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new IllegalArgumentException("Station code must follow format AF-XXXXXX (6 digits)");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code is required and cannot be blank");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("Available volume is required");
        }
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }

    /**
     * Creates a new station before it is persisted.
     *
     * @param stationCode unique station code
     * @param locationCode station location
     * @param availableVolume volume available for reservations
     * @return the new station
     */
    public static WaterStation create(String stationCode, String locationCode, WaterVolume availableVolume) {
        return new WaterStation(null, stationCode, locationCode, availableVolume, null, null);
    }

    /**
     * Calculates availability from the reservation volume and dispatch-point occupancy.
     *
     * @return the current calculated status
     */
    public StationStatus getStationStatus() {
        return availableVolume.isPositive() && activeOrderId == null
                ? StationStatus.AVAILABLE : StationStatus.UNAVAILABLE;
    }

    /**
     * Determines whether the station can accept a supply order.
     *
     * @return true only when the station is available
     */
    public boolean isEligibleForSupply() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    /**
     * Reserves a volume and occupies the station's single dispatch point.
     *
     * @param orderId generated identifier of the order
     * @param requestedVolume volume to reserve
     */
    public void reserve(Long orderId, WaterVolume requestedVolume) {
        if (orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("Order identifier must be positive");
        }
        if (requestedVolume == null || !isEligibleForSupply()) {
            throw new IllegalStateException("Station is not available");
        }
        this.availableVolume = this.availableVolume.subtract(requestedVolume);
        this.activeOrderId = orderId;
    }
}
