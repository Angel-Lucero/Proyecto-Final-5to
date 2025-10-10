package org.freelance.backend.dominio.exception;

public class TareaNoExisteException extends RuntimeException {
    public TareaNoExisteException(String tareanoencontrada) {
        super("La tarea no" + tareanoencontrada + "fue encontrada en el sistema");
    }
}
