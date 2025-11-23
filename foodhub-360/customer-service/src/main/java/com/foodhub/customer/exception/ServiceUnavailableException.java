package com.foodhub.customer.exception;

/**
 * Exception thrown when a service is unavailable
 */
public class ServiceUnavailableException extends RuntimeException {
    private final ErrorCode errorCode;
    
    public ServiceUnavailableException(String message) {
        super(message);
        this.errorCode = ErrorCode.SERVICE_UNAVAILABLE;
    }
    
    public ServiceUnavailableException(String message, ErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public ServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = ErrorCode.SERVICE_UNAVAILABLE;
    }
    
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}

