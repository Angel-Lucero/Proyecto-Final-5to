package org.freelance.backend.dominio.exception;

public class ProyectoNoExisteException extends RuntimeException {
  public ProyectoNoExisteException(String proyectonoexiste) {
    super("El proyecto" + proyectonoexiste + "no fue encontrado");
  }
}