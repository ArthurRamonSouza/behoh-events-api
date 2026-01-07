package com.behoh.events.exception;

public class BusinessException extends RuntimeException {

    public BusinessException(String resource, String constraint) {
        super(resource + " teve a seguinte regra sendo violada: " + constraint);
    }

}
