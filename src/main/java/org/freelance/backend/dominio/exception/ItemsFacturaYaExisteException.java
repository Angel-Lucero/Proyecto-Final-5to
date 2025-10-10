package org.freelance.backend.dominio.exception;

public class ItemsFacturaYaExisteException extends RuntimeException {
    public ItemsFacturaYaExisteException(String ItemsFacturaencontrado) {
        super("El ItemsFactura" + ItemsFacturaencontrado + "fue encontrado en el sistema");
    }
}
