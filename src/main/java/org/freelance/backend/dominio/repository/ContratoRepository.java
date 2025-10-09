package org.freelance.backend.dominio.repository;

import org.freelance.backend.dominio.dto.ContratoDto;
import org.freelance.backend.dominio.dto.ModContratoDto;

import java.util.List;

public interface ContratoRepository {
    List<ContratoDto> obtenerTodoContratos();
    ContratoDto obtenerContratoPorCodigo(Long codigo);
    ContratoDto guardarContrato(ContratoDto contratoDto);
    ContratoDto modificarContrato(Long codigo, ModContratoDto contratoDto);
    void eliminarContrato(Long codigo);
}
