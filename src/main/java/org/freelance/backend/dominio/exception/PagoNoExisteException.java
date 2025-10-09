package org.freelance.backend.dominio.exception;

public class PagoNoExisteException extends RuntimeException {
    public PagoNoExisteException(String pagocancelado) {
        super("El pago" + pagocancelado + "no existe en el sistema");
    }
}
