package org.freelance.backend.dominio.exception;

public class TareaYaExisteException extends RuntimeException {
    public TareaYaExisteException(String tareahecha) {
        super("La tarea fue" + tareahecha + "encontrada en el sistema");
    }
}
