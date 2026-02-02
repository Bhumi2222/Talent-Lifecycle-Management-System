package com.interview.exception;

import com.interview.dao.ApiResponseDao;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponseDao<Object>> handleBadCredentialsException(BadCredentialsException e) {
        log.error("Bad credentials: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponseDao.error(
                    HttpStatus.UNAUTHORIZED.value(),
                    ErrorCode.INVALID_CREDENTIALS.getMessage(),
                    ErrorCode.INVALID_CREDENTIALS.name()
                ));
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponseDao<Object>> handleIllegalArgumentException(IllegalArgumentException e) {
        log.error("Illegal argument: {}", e.getMessage());
        ErrorCode errorCode = determineErrorCode(e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponseDao.error(
                    HttpStatus.BAD_REQUEST.value(),
                    e.getMessage(),
                    errorCode.name()
                ));
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseDao<Map<String, String>>> handleValidationExceptions(
            MethodArgumentNotValidException e) {
        log.error("Validation error: {}", e.getMessage());
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponseDao.error(
                    HttpStatus.BAD_REQUEST.value(),
                    ErrorCode.VALIDATION_ERROR.getMessage(),
                    ErrorCode.VALIDATION_ERROR.name()
                ));
    }
    
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ApiResponseDao<Object>> handleMaxUploadSizeExceededException(
            MaxUploadSizeExceededException e) {
        log.error("File size exceeded: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponseDao.error(
                    HttpStatus.BAD_REQUEST.value(),
                    ErrorCode.RESUME_SIZE_EXCEEDED.getMessage(),
                    ErrorCode.RESUME_SIZE_EXCEEDED.name()
                ));
    }
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponseDao<Object>> handleAccessDeniedException(AccessDeniedException e) {
        log.error("Access denied: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponseDao.error(
                    HttpStatus.FORBIDDEN.value(),
                    ErrorCode.UNAUTHORIZED_ACCESS.getMessage(),
                    ErrorCode.UNAUTHORIZED_ACCESS.name()
                ));
    }
    
    @ExceptionHandler(ResumeParsingException.class)
    public ResponseEntity<ApiResponseDao<Object>> handleResumeParsingException(ResumeParsingException e) {
        log.error("Resume parsing failed: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponseDao.error(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    ErrorCode.RESUME_PARSING_FAILED.getMessage(),
                    ErrorCode.RESUME_PARSING_FAILED.name()
                ));
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDao<Object>> handleGenericException(Exception e) {
        log.error("Unexpected error: ", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponseDao.error(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    ErrorCode.INTERNAL_SERVER_ERROR.getMessage(),
                    ErrorCode.INTERNAL_SERVER_ERROR.name()
                ));
    }
    
    private ErrorCode determineErrorCode(String message) {
        if (message.contains("email") && message.contains("exists")) {
            return ErrorCode.EMAIL_ALREADY_EXISTS;
        } else if (message.contains("file") || message.contains("resume")) {
            if (message.contains("size")) {
                return ErrorCode.RESUME_SIZE_EXCEEDED;
            } else if (message.contains("format") || message.contains("type")) {
                return ErrorCode.INVALID_RESUME_FORMAT;
            }
            return ErrorCode.RESUME_UPLOAD_ERROR;
        }
        return ErrorCode.VALIDATION_ERROR;
    }
}

