package com.kishore.loans.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resourceName,String fieldName,String fieldValue) {
        super(String.format("%s is Not found with %s: %s",resourceName,fieldName,fieldValue));
    }
}
