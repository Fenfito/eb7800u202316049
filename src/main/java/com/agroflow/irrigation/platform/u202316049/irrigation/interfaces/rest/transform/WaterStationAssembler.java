package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.WaterVolumeResource;
import org.springframework.stereotype.Component;

/**
 * Maps water station aggregates to API resources.
 *
 * @author Jefferson Morales
 */
@Component
public class WaterStationAssembler {
    public WaterStationResource toResource(WaterStation station) {
        return new WaterStationResource(station.getId(), station.getStationCode(), station.getLocationCode(),
                new WaterVolumeResource(station.getAvailableVolume().amount(), station.getAvailableVolume().unit()),
                station.getActiveOrderId(), station.getStationStatus());
    }
}
