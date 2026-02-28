package com.ecommerce.project.exceptions;

import java.io.Serial;

// Custom exception for business rule violations
public class APIException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 1L;

    public APIException(){
    }

    // Creates exception with message
    public APIException(String message) {
        super(message);
    }
}
