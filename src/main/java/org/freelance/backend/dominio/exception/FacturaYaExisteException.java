package org.freelance.backend.dominio.exception;

public class FacturaYaExisteException extends RuntimeException {
    public FacturaYaExisteException(String facturahecha) {
        super("La factura se" + facturahecha + "encontro en el sistema");
    }
}
