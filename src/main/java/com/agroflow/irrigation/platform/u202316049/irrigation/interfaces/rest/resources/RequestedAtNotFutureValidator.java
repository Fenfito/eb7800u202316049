package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * Applies the requested-at temporal rule using the required Peru time zone.
 *
 * @author Jefferson Morales
 */
public class RequestedAtNotFutureValidator implements ConstraintValidator<RequestedAtNotFuture, LocalDateTime> {
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    @Override
    public boolean isValid(LocalDateTime value, ConstraintValidatorContext context) {
        return value == null || !value.isAfter(LocalDateTime.now(LIMA_ZONE));
    }
}
