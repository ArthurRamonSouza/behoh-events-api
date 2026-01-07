package com.behoh.events.exception;

public class BusinessException extends RuntimeException {

    public BusinessException(String resource, String rule) {
        super(resource + " teve a seguinte regra sendo violada: " + rule);
    }

}
