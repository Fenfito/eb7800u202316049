package com.agroflow.irrigation.platform.u202316049.irrigation.application.services;

import com.agroflow.irrigation.platform.u202316049.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202316049.irrigation.application.exceptions.IrrigationException;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories.WaterStationRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Handles the transactional creation of supply orders.
 *
 * @author Jefferson Morales
 */
@Service
public class SupplyOrderCommandService {
    private final SupplyOrderRepository orderRepository;
    private final WaterStationRepository stationRepository;
    private final ApplicationEventPublisher eventPublisher;

    public SupplyOrderCommandService(SupplyOrderRepository orderRepository,
                                     WaterStationRepository stationRepository,
                                     ApplicationEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.stationRepository = stationRepository;
        this.eventPublisher = eventPublisher;
    }

    /**
     * Persists a pending order and publishes its event before transaction commit.
     *
     * @param command order details supplied by the client
     * @return the persisted order
     */
    @Transactional
    public SupplyOrder create(CreateSupplyOrderCommand command) {
        WaterStation station = stationRepository.findById(command.stationId())
                .orElseThrow(() -> new IrrigationException(HttpStatus.NOT_FOUND, "station.not-found"));
        if (!station.isEligibleForSupply()) {
            throw new IrrigationException(HttpStatus.CONFLICT, "station.unavailable");
        }
        if (!station.getAvailableVolume().unit().equals(command.requestedVolume().unit())) {
            throw new IrrigationException(HttpStatus.UNPROCESSABLE_ENTITY, "order.unit-mismatch");
        }
        if (command.requestedVolume().amount().compareTo(station.getAvailableVolume().amount()) > 0) {
            throw new IrrigationException(HttpStatus.UNPROCESSABLE_ENTITY, "order.insufficient-volume");
        }

        SupplyOrder pending = new SupplyOrder(null, command.stationId(), command.farmCode(),
                command.requestedVolume(), OrderStatus.PENDING, command.requestedAt());
        SupplyOrder persisted = orderRepository.save(pending);
        eventPublisher.publishEvent(new SupplyOrderCreatedEvent(persisted.getStationId(),
                persisted.getId(), persisted.getRequestedVolume(), persisted.getRequestedAt()));
        return persisted;
    }
}
