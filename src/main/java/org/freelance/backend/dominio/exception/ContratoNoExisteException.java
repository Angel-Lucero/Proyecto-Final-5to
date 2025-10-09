package org.freelance.backend.dominio.exception;

public class ContratoNoExisteException extends RuntimeException {
  public ContratoNoExisteException(String contratonoaceptado) {
    super("El contrato no" + contratonoaceptado + "existe");
  }
}