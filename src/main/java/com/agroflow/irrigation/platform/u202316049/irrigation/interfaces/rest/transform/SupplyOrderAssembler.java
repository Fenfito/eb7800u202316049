package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202316049.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.CreateSupplyOrderResource;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.WaterVolumeResource;
import com.agroflow.irrigation.platform.u202316049.shared.domain.model.valueobjects.WaterVolume;
import org.springframework.stereotype.Component;

/**
 * Maps supply order API resources to commands and aggregates back to resources.
 *
 * @author Jefferson Morales
 */
@Component
public class SupplyOrderAssembler {
    public CreateSupplyOrderCommand toCommand(CreateSupplyOrderResource resource) {
        WaterVolume volume = new WaterVolume(resource.requestedVolume().amount(), resource.requestedVolume().unit());
        return new CreateSupplyOrderCommand(resource.stationId(), resource.farmCode(), volume, resource.requestedAt());
    }

    public SupplyOrderResource toResource(SupplyOrder order) {
        return new SupplyOrderResource(order.getId(), order.getStationId(), order.getFarmCode(),
                new WaterVolumeResource(order.getRequestedVolume().amount(), order.getRequestedVolume().unit()),
                order.getOrderStatus(), order.getRequestedAt());
    }
}
