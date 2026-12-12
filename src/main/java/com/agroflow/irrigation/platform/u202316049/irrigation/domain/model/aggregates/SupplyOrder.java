package com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

/**
 * Aggregate root representing a producer's water supply reservation.
 *
 * @author Jefferson Morales
 */
@Getter
public class SupplyOrder {
    private static final Pattern FARM_CODE_PATTERN = Pattern.compile("^[A-Z]{3}\\d{3}$");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private final Long id;
    private final Long stationId;
    private final String farmCode;
    private final WaterVolume requestedVolume;
    private final OrderStatus orderStatus;
    private final LocalDateTime requestedAt;

    /**
     * Creates a supply order and validates its domain invariants.
     *
     * @param id generated identifier, or null before persistence
     * @param stationId associated station identifier
     * @param farmCode producer farm code
     * @param requestedVolume positive requested water amount
     * @param orderStatus initial or persisted order status
     * @param requestedAt request date and time in Lima local time
     */
    public SupplyOrder(Long id, Long stationId, String farmCode, WaterVolume requestedVolume,
                       OrderStatus orderStatus, LocalDateTime requestedAt) {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("Station identifier must be positive");
        }
        if (farmCode == null || !FARM_CODE_PATTERN.matcher(farmCode).matches()) {
            throw new IllegalArgumentException("Farm code must contain three uppercase letters and three digits");
        }
        if (requestedVolume == null || !requestedVolume.isPositive()) {
            throw new IllegalArgumentException("Requested volume must be positive");
        }
        if (orderStatus == null) {
            throw new IllegalArgumentException("Order status is required");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("Requested date and time cannot be in the future");
        }
        this.id = id;
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = requestedVolume;
        this.orderStatus = orderStatus;
        this.requestedAt = requestedAt;
    }

    /**
     * Creates a pending order before persistence.
     *
     * @param stationId associated station identifier
     * @param farmCode producer farm code
     * @param requestedVolume requested water amount
     * @param requestedAt request date and time
     * @return a pending supply order
     */
    public static SupplyOrder pending(Long stationId, String farmCode, WaterVolume requestedVolume,
                                       LocalDateTime requestedAt) {
        return new SupplyOrder(null, stationId, farmCode, requestedVolume, OrderStatus.PENDING, requestedAt);
    }
}
