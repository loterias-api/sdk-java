package com.loteriaapi.sdk;

import java.util.Map;

/**
 * Exception thrown by the Loteria API SDK
 */
public class LoteriaApiException extends Exception {
    private final String errorCode;
    private final int statusCode;
    private final Map<String, Object> details;

    public LoteriaApiException(String message, String errorCode, int statusCode) {
        this(message, errorCode, statusCode, null);
    }

    public LoteriaApiException(String message, String errorCode, int statusCode, Map<String, Object> details) {
        super(message);
        this.errorCode = errorCode;
        this.statusCode = statusCode;
        this.details = details;
    }

    /**
     * Get the API error code
     */
    public String getErrorCode() {
        return errorCode;
    }

    /**
     * Get the HTTP status code
     */
    public int getStatusCode() {
        return statusCode;
    }

    /**
     * Get additional error details
     */
    public Map<String, Object> getDetails() {
        return details;
    }

    @Override
    public String toString() {
        return String.format("LoteriaApiException(%s): %s", errorCode, getMessage());
    }
}
