package org.freelance.backend.dominio.exception;

public class ClienteNoExisteException extends RuntimeException {
    public ClienteNoExisteException(String mensajeCliente) {
        super("El cliente no existe: " + mensajeCliente + "en el sistema");
    }
}
