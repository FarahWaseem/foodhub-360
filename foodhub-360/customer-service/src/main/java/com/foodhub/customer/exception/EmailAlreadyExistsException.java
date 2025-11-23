package com.foodhub.customer.exception;

/**
 * Exception thrown when email already exists
 */
public class EmailAlreadyExistsException extends RuntimeException {
    private final ErrorCode errorCode;
    
    public EmailAlreadyExistsException(String message) {
        super(message);
        this.errorCode = ErrorCode.EMAIL_ALREADY_EXISTS;
    }
    
    public EmailAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = ErrorCode.EMAIL_ALREADY_EXISTS;
    }
    
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}