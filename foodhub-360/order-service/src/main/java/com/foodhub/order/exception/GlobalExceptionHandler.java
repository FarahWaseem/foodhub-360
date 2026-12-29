package com.foodhub.order.exception;

import org.springframework.security.access.AccessDeniedException;
import com.foodhub.order.dto.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.mongodb.UncategorizedMongoDbException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Global exception handler for Order Service
 * Provides centralized exception handling with unified error response format
 */
@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Extracts or generates a request ID for tracing
     */
    private String getOrGenerateRequestId(HttpServletRequest request) {
        String requestId = request.getHeader("X-Request-Id");
        if (requestId == null || requestId.isEmpty()) {
            requestId = UUID.randomUUID().toString();
        }
        // Store in MDC for logging
        MDC.put("requestId", requestId);
        return requestId;
    }

    /**
     * Creates a standardized error response
     */
    private ErrorResponse buildErrorResponse(
            HttpStatus status,
            String error,
            String errorCode,
            String message,
            HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        return ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(status.value())
                .error(error)
                .errorCode(errorCode)
                .message(message)
                .path(request.getRequestURI())
                .requestId(requestId)
                .build();
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleOrderNotFoundException(
            OrderNotFoundException ex, HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Order not found - ErrorCode: {}, Message: {}, Path: {}, Method: {}, RequestId: {}", 
                errorCode.getCode(), ex.getMessage(), request.getRequestURI(), request.getMethod(), requestId);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.NOT_FOUND,
                "Order Not Found",
                errorCode.getCode(),
                ex.getMessage(),
                request);
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCustomerNotFoundException(
            CustomerNotFoundException ex, HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Customer not found - ErrorCode: {}, Message: {}, Path: {}, Method: {}, RequestId: {}", 
                errorCode.getCode(), ex.getMessage(), request.getRequestURI(), request.getMethod(), requestId);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.NOT_FOUND,
                "Customer Not Found",
                errorCode.getCode(),
                ex.getMessage(),
                request);
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            ValidationException ex, HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Validation exception - ErrorCode: {}, Message: {}, Path: {}, Method: {}, RequestId: {}", 
                errorCode.getCode(), ex.getMessage(), request.getRequestURI(), request.getMethod(), requestId);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Validation Failed",
                errorCode.getCode(),
                ex.getMessage(),
                request);
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseException(
            DatabaseException ex, HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Database exception - ErrorCode: {}, Message: {}, Path: {}, Method: {}, RequestId: {}, Cause: {}", 
                errorCode.getCode(), ex.getMessage(), request.getRequestURI(), request.getMethod(), requestId,
                ex.getCause() != null ? ex.getCause().getMessage() : "N/A", ex);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Database Error",
                errorCode.getCode(),
                ex.getMessage(),
                request);
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(ServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse> handleServiceUnavailableException(
            ServiceUnavailableException ex, HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Service unavailable - ErrorCode: {}, Message: {}, Path: {}, Method: {}, RequestId: {}", 
                errorCode.getCode(), ex.getMessage(), request.getRequestURI(), request.getMethod(), requestId);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Service Unavailable",
                errorCode.getCode(),
                ex.getMessage(),
                request);
        
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(errorResponse);
    }

    @ExceptionHandler(UncategorizedMongoDbException.class)
    public ResponseEntity<ErrorResponse> handleUncategorizedMongoDbException(
            UncategorizedMongoDbException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("MongoDB exception - Path: {}, Method: {}, RequestId: {}, Cause: {}", 
                request.getRequestURI(), request.getMethod(), requestId,
                ex.getCause() != null ? ex.getCause().getMessage() : "N/A", ex);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Database Error",
                ErrorCode.DATABASE_ERROR.getCode(),
                "MongoDB operation failed",
                request);
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolationException(
            DataIntegrityViolationException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Data integrity violation - Path: {}, Method: {}, RequestId: {}, Cause: {}", 
                request.getRequestURI(), request.getMethod(), requestId,
                ex.getCause() != null ? ex.getCause().getMessage() : "N/A", ex);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.CONFLICT,
                "Data Integrity Violation",
                ErrorCode.DATA_INTEGRITY_VIOLATION.getCode(),
                "Data integrity constraint violation occurred",
                request);
        
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ErrorResponse> handleDataAccessException(
            DataAccessException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Data access exception - Path: {}, Method: {}, RequestId: {}, Cause: {}", 
                request.getRequestURI(), request.getMethod(), requestId,
                ex.getCause() != null ? ex.getCause().getMessage() : "N/A", ex);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Database Error",
                ErrorCode.DATABASE_ERROR.getCode(),
                "Database operation failed",
                request);
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Validation error - Path: {}, Method: {}, RequestId: {}, ErrorCount: {}", 
                request.getRequestURI(), request.getMethod(), requestId, ex.getBindingResult().getErrorCount());
        
        List<ErrorResponse.ValidationError> validationErrors = new ArrayList<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            Object rejectedValue = ((FieldError) error).getRejectedValue();
            
            validationErrors.add(ErrorResponse.ValidationError.builder()
                    .field(fieldName)
                    .message(errorMessage)
                    .rejectedValue(rejectedValue)
                    .build());
        });
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Validation Failed",
                ErrorCode.VALIDATION_ERROR.getCode(),
                "Request validation failed",
                request);
        errorResponse.setValidationErrors(validationErrors);
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Type mismatch error - Parameter: {}, Required Type: {}, Path: {}, Method: {}, RequestId: {}", 
                ex.getName(), ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "unknown",
                request.getRequestURI(), request.getMethod(), requestId);
        
        String message = String.format("Parameter '%s' should be of type %s", 
                ex.getName(), ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "unknown");
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Type Mismatch",
                ErrorCode.TYPE_MISMATCH.getCode(),
                message,
                request);
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingParameter(
            MissingServletRequestParameterException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Missing parameter error - Parameter: {}, Path: {}, Method: {}, RequestId: {}", 
                ex.getParameterName(), request.getRequestURI(), request.getMethod(), requestId);
        
        String message = String.format("Required parameter '%s' is missing", ex.getParameterName());
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Missing Parameter",
                ErrorCode.MISSING_PARAMETER.getCode(),
                message,
                request);
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Message not readable error - Path: {}, Method: {}, RequestId: {}, Cause: {}", 
                request.getRequestURI(), request.getMethod(), requestId,
                ex.getCause() != null ? ex.getCause().getMessage() : "N/A");
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Invalid Request Body",
                ErrorCode.INVALID_REQUEST_BODY.getCode(),
                "Request body is malformed or invalid",
                request);
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMethodNotSupported(
            HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Method not supported error - Method: {}, Supported: {}, Path: {}, RequestId: {}", 
                ex.getMethod(), ex.getSupportedHttpMethods(), request.getRequestURI(), requestId);
        
        String message = String.format("Method '%s' is not supported. Supported methods: %s",
                ex.getMethod(), ex.getSupportedHttpMethods());
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.METHOD_NOT_ALLOWED,
                "Method Not Allowed",
                ErrorCode.METHOD_NOT_ALLOWED.getCode(),
                message,
                request);
        
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(errorResponse);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoHandlerFound(
            NoHandlerFoundException ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("No handler found error - Path: {}, Method: {}, RequestId: {}", 
                request.getRequestURI(), request.getMethod(), requestId);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.NOT_FOUND,
                "Not Found",
                ErrorCode.ENDPOINT_NOT_FOUND.getCode(),
                "The requested endpoint was not found",
                request);
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDenied(
            AccessDeniedException ex, HttpServletRequest request) {
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.FORBIDDEN, "Forbidden", "ACCESS_DENIED", "You are not allowed to do this", request);

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex, HttpServletRequest request) {
        String requestId = getOrGenerateRequestId(request);
        
        log.error("Unexpected error occurred - Path: {}, Method: {}, RequestId: {}, Exception: {}, Cause: {}", 
                request.getRequestURI(), request.getMethod(), requestId, ex.getClass().getSimpleName(),
                ex.getCause() != null ? ex.getCause().getMessage() : "N/A", ex);
        
        ErrorResponse errorResponse = buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                ErrorCode.INTERNAL_SERVER_ERROR.getCode(),
                "An unexpected error occurred. Please try again later.",
                request);
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
