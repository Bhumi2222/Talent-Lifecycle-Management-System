package com.interview.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    
    // Authentication Errors (1000-1099)
    INVALID_CREDENTIALS(1001, "Invalid email or password"),
    UNAUTHORIZED_ACCESS(1002, "Unauthorized access"),
    TOKEN_EXPIRED(1003, "JWT token has expired"),
    TOKEN_INVALID(1004, "Invalid JWT token"),
    
    // Registration Errors (1100-1199)
    EMAIL_ALREADY_EXISTS(1101, "Email already exists"),
    REGISTRATION_FAILED(1102, "Registration failed"),
    INVALID_REGISTRATION_DATA(1103, "Invalid registration data"),
    
    // Resume Upload Errors (1200-1299)
    RESUME_UPLOAD_ERROR(1201, "Resume upload failed"),
    INVALID_RESUME_FORMAT(1202, "Invalid resume file format"),
    RESUME_SIZE_EXCEEDED(1203, "Resume file size exceeds maximum allowed"),
    RESUME_PARSING_FAILED(1204, "Resume parsing failed"),
    RESUME_NOT_FOUND(1205, "Resume not found"),
    
    // Validation Errors (1300-1399)
    VALIDATION_ERROR(1301, "Validation error"),
    MISSING_REQUIRED_FIELD(1302, "Missing required field"),
    
    // Server Errors (5000-5099)
    INTERNAL_SERVER_ERROR(5001, "Internal server error"),
    DATABASE_ERROR(5002, "Database operation failed"),
    EXTERNAL_SERVICE_ERROR(5003, "External service error");
    
    private final Integer code;
    private final String message;
    
    ErrorCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}

