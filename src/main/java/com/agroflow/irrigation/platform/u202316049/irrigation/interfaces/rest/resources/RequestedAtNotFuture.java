package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Validates that a local request timestamp is not in the future in Lima time.
 *
 * @author Jefferson Morales
 */
@Documented
@Constraint(validatedBy = RequestedAtNotFutureValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.RECORD_COMPONENT})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequestedAtNotFuture {
    String message() default "{validation.requested-at.future}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
