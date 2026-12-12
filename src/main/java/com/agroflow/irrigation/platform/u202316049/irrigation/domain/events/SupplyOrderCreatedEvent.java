package com.agroflow.irrigation.platform.u202316049.irrigation.domain.events;

import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

/**
 * Event raised after a pending supply order receives its generated identifier.
 *
 * @author Jefferson Morales
 */
public record SupplyOrderCreatedEvent(Long stationId, Long orderId, WaterVolume requestedVolume,
                                      LocalDateTime requestedAt) {
}
