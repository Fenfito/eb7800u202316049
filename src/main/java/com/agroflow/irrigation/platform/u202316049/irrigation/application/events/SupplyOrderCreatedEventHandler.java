package com.agroflow.irrigation.platform.u202316049.irrigation.application.events;

import com.agroflow.irrigation.platform.u202316049.irrigation.application.exceptions.IrrigationException;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202316049.shared.application.Result;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Synchronously applies the station reservation caused by a created order.
 *
 * @author Jefferson Morales
 */
@Component
public class SupplyOrderCreatedEventHandler {
    private final WaterStationRepository stationRepository;

    public SupplyOrderCreatedEventHandler(WaterStationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    /**
     * Revalidates and applies the reservation inside the order transaction.
     *
     * @param event created order details
     */
    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void handle(SupplyOrderCreatedEvent event) {
        WaterStation station = stationRepository.findById(event.stationId())
                .orElseThrow(() -> new IrrigationException(HttpStatus.NOT_FOUND, "station.not-found"));
        if (event.orderId().equals(station.getActiveOrderId())) {
            return;
        }
        Result<Void> result = reserve(station, event);
        if (result instanceof Result.Failure<?> failure) {
            HttpStatus status = switch (failure.messageKey()) {
                case "station.unavailable" -> HttpStatus.CONFLICT;
                case "order.unit-mismatch", "order.insufficient-volume" -> HttpStatus.UNPROCESSABLE_ENTITY;
                default -> HttpStatus.BAD_REQUEST;
            };
            throw new IrrigationException(status, failure.messageKey());
        }
    }

    private Result<Void> reserve(WaterStation station, SupplyOrderCreatedEvent event) {
        if (!station.isEligibleForSupply()) {
            return Result.failure("station.unavailable");
        }
        if (!station.getAvailableVolume().unit().equals(event.requestedVolume().unit())) {
            return Result.failure("order.unit-mismatch");
        }
        if (event.requestedVolume().amount().compareTo(station.getAvailableVolume().amount()) > 0) {
            return Result.failure("order.insufficient-volume");
        }
        station.reserve(event.orderId(), event.requestedVolume());
        stationRepository.save(station);
        return Result.success(null);
    }
}
