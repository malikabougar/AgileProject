package com.agile.project.exception;


public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(String field, Object value) {
        super(String.format("Valeur invalide pour %s : '%s'", field, value));
    }
}
