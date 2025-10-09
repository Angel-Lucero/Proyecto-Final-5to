package org.freelance.backend.dominio.exception;

public class ProyectoYaExisteException extends RuntimeException {
    public ProyectoYaExisteException(String proyetoencontrado) {
        super("El proyecto" + proyetoencontrado + "fue encontrado");
    }
}