package com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.controllers;

import com.agroflow.irrigation.platform.u202316049.irrigation.application.exceptions.IrrigationException;
import com.agroflow.irrigation.platform.u202316049.irrigation.interfaces.rest.resources.ApiErrorResource;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.MessageSource;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Locale;

/**
 * Converts application, validation and concurrency failures into localized responses.
 *
 * @author Jefferson Morales
 */
@RestControllerAdvice
public class ApiExceptionHandler {
    private final MessageSource messageSource;

    public ApiExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(IrrigationException.class)
    public org.springframework.http.ResponseEntity<ApiErrorResource> handleIrrigation(
            IrrigationException exception, Locale locale) {
        return response(exception.getStatus(), messageSource.getMessage(exception.getMessageKey(), null, locale));
    }

    @ExceptionHandler({ObjectOptimisticLockingFailureException.class, OptimisticLockingFailureException.class})
    public org.springframework.http.ResponseEntity<ApiErrorResource> handleOptimisticLock(
            RuntimeException exception, Locale locale) {
        return response(HttpStatus.CONFLICT,
                messageSource.getMessage("station.concurrent-conflict", null, locale));
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, ConstraintViolationException.class,
            IllegalArgumentException.class, HttpMessageNotReadableException.class})
    public org.springframework.http.ResponseEntity<ApiErrorResource> handleBadRequest(
            Exception exception, Locale locale) {
        String message = messageSource.getMessage("request.invalid", null, locale);
        if (exception instanceof MethodArgumentNotValidException validationException) {
            FieldError fieldError = validationException.getBindingResult().getFieldError();
            if (fieldError != null && fieldError.getDefaultMessage() != null
                    && fieldError.getDefaultMessage().startsWith("{")) {
                String key = fieldError.getDefaultMessage().substring(1, fieldError.getDefaultMessage().length() - 1);
                message = messageSource.getMessage(key, null, locale);
            } else if (fieldError != null && fieldError.getDefaultMessage() != null) {
                message = fieldError.getDefaultMessage();
            }
        }
        return response(HttpStatus.BAD_REQUEST, message);
    }

    private org.springframework.http.ResponseEntity<ApiErrorResource> response(HttpStatus status, String message) {
        ApiErrorResource body = new ApiErrorResource(status.value(), message);
        return org.springframework.http.ResponseEntity.status(status).body(body);
    }
}
