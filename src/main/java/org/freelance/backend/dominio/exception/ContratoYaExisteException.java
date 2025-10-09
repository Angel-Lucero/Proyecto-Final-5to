package org.freelance.backend.dominio.exception;

public class ContratoYaExisteException extends RuntimeException {
    public ContratoYaExisteException(String contratoaceptado) {
        super("El contrado fue" + contratoaceptado + "encontrado");
    }
}