package org.freelance.backend.dominio.exception;

public class FreelancerYaExisteException extends RuntimeException {
    public FreelancerYaExisteException(String existe) {
        super("El Freenlacer " + existe + " ya existe");
    }
}