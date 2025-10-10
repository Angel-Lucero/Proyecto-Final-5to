package org.freelance.backend.dominio.exception;

public class PagoYaExisteException extends RuntimeException {
    public PagoYaExisteException(String pagohecho) {
        super("El pago" + pagohecho + "fue encontrado en el sistema");
    }
}
