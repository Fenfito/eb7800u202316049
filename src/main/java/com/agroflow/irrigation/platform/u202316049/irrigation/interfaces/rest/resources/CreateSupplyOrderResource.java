package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

/**
 * Request representation for creating a supply order.
 *
 * @author Jefferson Morales
 */
@Schema(description = "Supply order reservation request")
public record CreateSupplyOrderResource(
        @NotNull(message = "{validation.station-id.required}")
        @Positive(message = "{validation.station-id.positive}")
        @Schema(example = "1", requiredMode = Schema.RequiredMode.REQUIRED) Long stationId,
        @NotBlank(message = "{validation.farm-code}")
        @Pattern(regexp = "^[A-Z]{3}\\d{3}$", message = "{validation.farm-code}")
        @Schema(example = "AGR456", requiredMode = Schema.RequiredMode.REQUIRED) String farmCode,
        @NotNull(message = "{validation.volume.required}") @Valid WaterVolumeResource requestedVolume,
        @NotNull(message = "{validation.requested-at.required}") @RequestedAtNotFuture
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(type = "string", example = "2026-12-10 10:30:00") LocalDateTime requestedAt) {
}
