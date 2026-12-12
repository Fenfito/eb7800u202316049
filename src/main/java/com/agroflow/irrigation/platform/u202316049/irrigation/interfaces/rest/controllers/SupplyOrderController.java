package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.controllers;

import com.agroflow.irrigation.platform.u202316049.irrigation.application.services.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.CreateSupplyOrderResource;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.transform.SupplyOrderAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST resource for creating water supply orders.
 *
 * @author Jefferson Morales
 */
@RestController
@RequestMapping("/api/v1/supply-orders")
@Tag(name = "Supply orders", description = "Reserve water at a station")
public class SupplyOrderController {
    private final SupplyOrderCommandService commandService;
    private final SupplyOrderAssembler assembler;

    public SupplyOrderController(SupplyOrderCommandService commandService, SupplyOrderAssembler assembler) {
        this.commandService = commandService;
        this.assembler = assembler;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a supply order", description = "Creates a pending reservation and occupies the station dispatch point.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Order created and reservation committed"),
            @ApiResponse(responseCode = "400", description = "Invalid order data"),
            @ApiResponse(responseCode = "404", description = "Station not found"),
            @ApiResponse(responseCode = "409", description = "Station unavailable or concurrent reservation"),
            @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient volume")
    })
    public SupplyOrderResource create(@Valid @RequestBody CreateSupplyOrderResource request) {
        return assembler.toResource(commandService.create(assembler.toCommand(request)));
    }
}
