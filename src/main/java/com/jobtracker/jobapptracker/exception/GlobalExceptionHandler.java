package com.jobtracker.jobapptracker.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jobtracker.jobapptracker.dto.ErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
    // marks exception handler takes validation exception as a parameter
    @ExceptionHandler(ValidationException.class)
        // the response entity is set to the error response DTO
        public ResponseEntity<ErrorResponse> handleValidationException(ValidationException ex) {
            ErrorResponse error = new ErrorResponse(ex.getMessage(),HttpStatus.BAD_REQUEST.value()); // create new error response
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

    @ExceptionHandler(JobApplicationNotFoundException.class)
        public ResponseEntity<ErrorResponse> handleNotFoundException(JobApplicationNotFoundException ex) {
            ErrorResponse error = new ErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    
    @ExceptionHandler(JobApplicationDuplicate.class)
        public ResponseEntity<ErrorResponse> handleDuplicateException(JobApplicationDuplicate ex) {
            ErrorResponse error = new ErrorResponse(ex.getMessage(), HttpStatus.CONFLICT.value());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }

    @ExceptionHandler(Exception.class)
        public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
            ex.printStackTrace();
            ErrorResponse error = new ErrorResponse("An unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR.value());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }

}