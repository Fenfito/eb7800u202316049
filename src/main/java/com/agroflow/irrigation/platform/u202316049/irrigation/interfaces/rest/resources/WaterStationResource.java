package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.valueobjects.StationStatus;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Water station response with calculated availability and no persistence metadata.
 *
 * @author Jefferson Morales
 */
@Schema(description = "Water station and its current calculated status")
public record WaterStationResource(Long id, String stationCode, String locationCode,
                                   WaterVolumeResource availableVolume, Long activeOrderId,
                                   StationStatus stationStatus) {
}
