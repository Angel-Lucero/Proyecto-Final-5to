package org.freelance.backend.dominio.exception;

public class FacturaNoExisteException extends RuntimeException {
    public FacturaNoExisteException(String facturacancelada) {
        super("La factura" + facturacancelada + "no fue encontrada");
    }
}
