package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.valueobjects.OrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Supply order response without internal persistence audit fields.
 *
 * @author Jefferson Morales
 */
@Schema(description = "Created supply order")
public record SupplyOrderResource(Long id, Long stationId, String farmCode, WaterVolumeResource requestedVolume,
                                  OrderStatus orderStatus,
                                  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
                                  LocalDateTime requestedAt) {
}
