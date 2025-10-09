package org.freelance.backend.dominio.exception;

public class ClienteYaExisteException extends RuntimeException {
  public ClienteYaExisteException(String mensajeCliente) {
    super("El cliente " + mensajeCliente + "existe en el sistema");
  }
}