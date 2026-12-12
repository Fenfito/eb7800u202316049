package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.controllers;

import com.agroflow.irrigation.platform.u202316049.irrigation.application.services.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.transform.WaterStationAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST resource for querying water stations.
 *
 * @author Jefferson Morales
 */
@RestController
@RequestMapping("/api/v1/water-stations")
@Tag(name = "Water stations", description = "Read water station availability")
public class WaterStationController {
    private final WaterStationQueryService queryService;
    private final WaterStationAssembler assembler;

    public WaterStationController(WaterStationQueryService queryService, WaterStationAssembler assembler) {
        this.queryService = queryService;
        this.assembler = assembler;
    }

    @GetMapping
    @Operation(summary = "List water stations", description = "Returns all stations and their calculated status.")
    @ApiResponses(@ApiResponse(responseCode = "200", description = "Water stations returned"))
    public List<WaterStationResource> findAll() {
        return queryService.findAll().stream().map(assembler::toResource).toList();
    }
}
