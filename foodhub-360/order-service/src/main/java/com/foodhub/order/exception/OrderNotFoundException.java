package com.foodhub.order.exception;

/**
 * Exception thrown when an order is not found
 */
public class OrderNotFoundException extends RuntimeException {
    private final ErrorCode errorCode;
    
    public OrderNotFoundException(String message) {
        super(message);
        this.errorCode = ErrorCode.ORDER_NOT_FOUND;
    }
    
    public OrderNotFoundException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = ErrorCode.ORDER_NOT_FOUND;
    }
    
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}