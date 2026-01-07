package com.behoh.events.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, String field, Object value) {
        super(resource + " não encontrado com " + field + ": " + value);
    }
}
