package com.agroflow.irrigation.platform.u202316049.irrigation.application.commands;

import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

/**
 * Command to reserve water at a station.
 *
 * @author Jefferson Morales
 */
public record CreateSupplyOrderCommand(Long stationId, String farmCode, WaterVolume requestedVolume,
                                       LocalDateTime requestedAt) {
}
