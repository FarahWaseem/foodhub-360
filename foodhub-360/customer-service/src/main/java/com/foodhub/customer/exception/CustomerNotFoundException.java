package com.foodhub.customer.exception;

/**
 * Exception thrown when a customer is not found
 */
public class CustomerNotFoundException extends RuntimeException {
    private final ErrorCode errorCode;
    
    public CustomerNotFoundException(String message) {
        super(message);
        this.errorCode = ErrorCode.CUSTOMER_NOT_FOUND;
    }
    
    public CustomerNotFoundException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = ErrorCode.CUSTOMER_NOT_FOUND;
    }
    
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}