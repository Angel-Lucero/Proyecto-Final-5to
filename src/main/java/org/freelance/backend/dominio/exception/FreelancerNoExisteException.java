package org.freelance.backend.dominio.exception;

public class FreelancerNoExisteException extends RuntimeException {
    public FreelancerNoExisteException(String noexiste) {
        super("El Freenlacer " + noexiste + " no existe");
    }
}