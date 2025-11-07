package com.logistica.componenteb.exception;

/**
 * Excepción lanzada cuando se intenta crear un recurso que ya existe
 */
public class ResourceAlreadyExistsException extends RuntimeException {

    public ResourceAlreadyExistsException(String message) {
        super(message);
    }

    public ResourceAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
