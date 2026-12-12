package com.agroflow.irrigation.platform.u202316049.shared.application;

/**
 * Represents either a successful application result or a domain failure.
 *
 * @param <T> successful result value type
 * @author Jefferson Morales
 */
public sealed interface Result<T> permits Result.Success, Result.Failure {
    /**
     * Successful operation value.
     *
     * @param value result value
     * @param <T> value type
     */
    record Success<T>(T value) implements Result<T> {
    }

    /**
     * Failed operation identified by a localized message key.
     *
     * @param messageKey message key describing the failure
     * @param <T> expected result value type
     */
    record Failure<T>(String messageKey) implements Result<T> {
    }

    static <T> Result<T> success(T value) {
        return new Success<>(value);
    }

    static <T> Result<T> failure(String messageKey) {
        return new Failure<>(messageKey);
    }
}
