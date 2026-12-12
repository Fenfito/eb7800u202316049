package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

/**
 * JSON representation of a water volume.
 *
 * @author Jefferson Morales
 */
@Schema(description = "Water amount and unit")
public record WaterVolumeResource(
        @NotNull(message = "{validation.volume.required}")
        @DecimalMin(value = "0.01", message = "{validation.volume.positive}")
        @Digits(integer = 13, fraction = 2, message = "{validation.volume.precision}")
        @Schema(example = "12.50") BigDecimal amount,
        @NotBlank(message = "{validation.volume.unit}")
        @Pattern(regexp = "^(M3|L)$", message = "{validation.volume.unit}")
        @Schema(example = "M3", allowableValues = {"M3", "L"}) String unit) {
}
