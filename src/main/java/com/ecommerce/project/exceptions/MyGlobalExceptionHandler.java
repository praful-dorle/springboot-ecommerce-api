package com.ecommerce.project.exceptions;

import com.ecommerce.project.payload.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

// Handles exceptions globally and returns JSON responses.

@RestControllerAdvice // Enables global exception handling for REST APIs
public class MyGlobalExceptionHandler {

    // Handles validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> myMethodArgumentNotValidException(MethodArgumentNotValidException e){
       // Store field → error message
        Map<String, String> response = new HashMap<>();

        // BindingResult holds all validation errors triggered by @Valid
        e.getBindingResult().getAllErrors().forEach(err->{

            // Extract field name where validation failed
            String fieldName = ((FieldError)err).getField();

            // Extract default validation message
            String message = err.getDefaultMessage();

            // Store error in response map
            response.put(fieldName, message);
        });

        // Return all validation errors with HTTP 400
        return new ResponseEntity<Map<String, String>>(response, HttpStatus.BAD_REQUEST);
    }

    // Handles resource not found errors
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse> myResourceNotFoundException(ResourceNotFoundException e){
        // Extract exception message
        String message = e.getMessage();

        // Wrap message inside standard API response structure
        APIResponse apiResponse = new APIResponse(message, false);

        //Returns API object
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }

    // Handles custom business exceptions
    @ExceptionHandler(APIException.class)
    public ResponseEntity<APIResponse> myAPIException(APIException e){

        // Business exception message
        String message = e.getMessage();

        // Wrap inside API response object
        APIResponse apiResponse = new APIResponse(message, false);

        // Return 400 Bad Request
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

}
