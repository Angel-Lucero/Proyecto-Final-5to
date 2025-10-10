package org.freelance.backend.dominio.exception;

public class ItemsFacturaNoExisteException extends RuntimeException {
    public ItemsFacturaNoExisteException(String ItemsFacturano) {
        super("El ItemsFactura" + ItemsFacturano + "no existe en el sistema");
    }
}
