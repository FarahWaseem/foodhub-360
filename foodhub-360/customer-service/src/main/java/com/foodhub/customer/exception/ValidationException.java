package com.foodhub.customer.exception;

/**
 * Exception thrown when validation fails
 */
public class ValidationException extends RuntimeException {
    private final ErrorCode errorCode;
    
    public ValidationException(String message) {
        super(message);
        this.errorCode = ErrorCode.VALIDATION_ERROR;
    }
    
    public ValidationException(String message, ErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = ErrorCode.VALIDATION_ERROR;
    }
    
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}

