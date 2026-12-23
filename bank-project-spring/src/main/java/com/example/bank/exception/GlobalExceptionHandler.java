package com.example.bank.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<?> handleAccountNotFound(AccountNotFoundException ex) {
        return buildResponse(HttpStatus.NOT_FOUND, "Not Found", ex.getMessage());
    }

    @ExceptionHandler(DuplicateAccountException.class)
    public ResponseEntity<?> handleDuplicate(DuplicateAccountException ex) {
        return buildResponse(HttpStatus.CONFLICT, "Already Exists", ex.getMessage());
    }

    @ExceptionHandler(GenericException.class)
    public ResponseEntity<?> handleGeneric(GenericException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage());
    }

    // Handles empty request body or invalid JSON syntax (e.g., sending no body to @RequestBody)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> handleMissingOrInvalidBody() {
        return buildResponse(HttpStatus.BAD_REQUEST, "Bad Request", "Request body is missing or malformed");
    }

    // Fallback safety net for any unexpected runtime exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAllUnhandled(Exception ex) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", ex.getMessage());
    }

    private ResponseEntity<?> buildResponse(HttpStatus status, String error, String message) {
        return ResponseEntity.status(status)
                .body(Map.of(
                        "timestamp", LocalDateTime.now(),
                        "status", status.value(),
                        "error", error,
                        "message", message != null ? message : "No details available"
                ));
    }
}
