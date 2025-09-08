package com.swiftlogistics.wms.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Standard error response structure for API exceptions.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {
    
    /**
     * Timestamp when the error occurred
     */
    private LocalDateTime timestamp;
    
    /**
     * HTTP status code
     */
    private int status;
    
    /**
     * Error type/category
     */
    private String error;
    
    /**
     * Detailed error message
     */
    private String message;
    
    /**
     * Request path where error occurred
     */
    private String path;
    
    /**
     * Validation errors (for field-specific validation failures)
     */
    private Map<String, String> validationErrors;
    
    /**
     * Additional error details
     */
    private Map<String, Object> details;
}
