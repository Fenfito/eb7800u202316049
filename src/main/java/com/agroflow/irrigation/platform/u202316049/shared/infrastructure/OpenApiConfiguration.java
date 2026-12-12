package com.agroflow.irrigation.platform.u202316049.shared.infrastructure;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

/**
 * General OpenAPI documentation for AgroFlow Irrigation.
 *
 * @author Jefferson Morales
 */
@Configuration
@OpenAPIDefinition(info = @Info(
        title = "AgroFlow Irrigation API",
        version = "1.0.0",
        description = "API for listing water stations and reserving water supply orders."
))
public class OpenApiConfiguration {
}
