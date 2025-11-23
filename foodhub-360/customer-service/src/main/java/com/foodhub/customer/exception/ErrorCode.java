package com.foodhub.customer.exception;

/**
 * Unified error codes for the Customer Service
 */
public enum ErrorCode {
    // Customer related errors (1000-1999)
    CUSTOMER_NOT_FOUND("CUST_1001", "Customer not found"),
    EMAIL_ALREADY_EXISTS("CUST_1002", "Email already exists"),
    
    // Validation errors (2000-2999)
    VALIDATION_ERROR("VAL_2001", "Validation failed"),
    INVALID_INPUT("VAL_2002", "Invalid input provided"),
    
    // Database errors (3000-3999)
    DATABASE_ERROR("DB_3001", "Database operation failed"),
    DATABASE_CONNECTION_ERROR("DB_3002", "Database connection error"),
    DATA_INTEGRITY_VIOLATION("DB_3003", "Data integrity violation"),
    
    // Service errors (4000-4999)
    SERVICE_UNAVAILABLE("SRV_4001", "Service unavailable"),
    EXTERNAL_SERVICE_ERROR("SRV_4002", "External service error"),
    
    // Request errors (5000-5999)
    INVALID_REQUEST_BODY("REQ_5001", "Invalid request body"),
    MISSING_PARAMETER("REQ_5002", "Required parameter is missing"),
    TYPE_MISMATCH("REQ_5003", "Parameter type mismatch"),
    METHOD_NOT_ALLOWED("REQ_5004", "HTTP method not allowed"),
    ENDPOINT_NOT_FOUND("REQ_5005", "Endpoint not found"),
    
    // Internal errors (9000-9999)
    INTERNAL_SERVER_ERROR("INT_9001", "Internal server error"),
    UNEXPECTED_ERROR("INT_9002", "Unexpected error occurred");
    
    private final String code;
    private final String description;
    
    ErrorCode(String code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
}

