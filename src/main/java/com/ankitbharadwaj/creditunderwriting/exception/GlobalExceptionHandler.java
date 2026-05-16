package com.ankitbharadwaj.creditunderwriting.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> customErrors = new HashMap<>();

        // Loop through all validation failures
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();

            // Extract the custom string you wrote inside the annotation message attribute
            String customMessage = error.getDefaultMessage();

            customErrors.put(fieldName, customMessage);
        });

        // Returns HTTP 400 alongside your clean map of custom messages
        return new ResponseEntity<>(customErrors, HttpStatus.BAD_REQUEST);
    }
}
