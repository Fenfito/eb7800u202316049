package com.agroflow.irrigation.platform.u202316049.irrigation.application.exceptions;

import org.springframework.http.HttpStatus;

/**
 * Localized API failure carrying its HTTP status and message key.
 *
 * @author Jefferson Morales
 */
public class IrrigationException extends RuntimeException {
    private final HttpStatus status;
    private final String messageKey;

    public IrrigationException(HttpStatus status, String messageKey) {
        super(messageKey);
        this.status = status;
        this.messageKey = messageKey;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessageKey() {
        return messageKey;
    }
}
