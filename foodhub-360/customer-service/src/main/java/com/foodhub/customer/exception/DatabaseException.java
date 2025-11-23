package com.foodhub.customer.exception;

/**
 * Exception thrown when database operations fail
 */
public class DatabaseException extends RuntimeException {
    private final ErrorCode errorCode;
    
    public DatabaseException(String message) {
        super(message);
        this.errorCode = ErrorCode.DATABASE_ERROR;
    }
    
    public DatabaseException(String message, ErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = ErrorCode.DATABASE_ERROR;
    }
    
    public DatabaseException(String message, ErrorCode errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }
    
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}

