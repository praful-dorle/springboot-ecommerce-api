package com.ecommerce.project.exceptions;

// Thrown when a requested resource is not found
public class ResourceNotFoundException extends RuntimeException{
    String resourceName;
    String field;
    String fieldName;
    Long filedId;

    public ResourceNotFoundException() {
    }

    // Used when field value is String
    public ResourceNotFoundException(String resourceName, String field, String fieldName) {
        super(String.format("%s not found with %s: %s", resourceName, field, fieldName ));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    // Used when field value is numeric id
    public ResourceNotFoundException(String resourceName,String field, Long filedId) {
        super(String.format("%s not found with %s: %d", resourceName, field, filedId));
        this.resourceName = resourceName;
        this.field = field;
        this.filedId = filedId;
    }


}
