package org.freelance.backend.dominio.service;

import org.freelance.backend.dominio.dto.ContratoDto;
import org.freelance.backend.dominio.dto.ModContratoDto;
import org.freelance.backend.dominio.repository.ContratoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContratoService {
    private final ContratoRepository contratoRepository;

    public ContratoService(ContratoRepository contratoRepository) {
        this.contratoRepository = contratoRepository;
    }

    public List<ContratoDto> obtenerTodoContratos() {
        return this.contratoRepository.obtenerTodoContratos();
    }

    public ContratoDto obtenerContratoPorCodigo(Long codigo) {
        return this.contratoRepository.obtenerContratoPorCodigo(codigo);
    }

    public ContratoDto guardarContrato(ContratoDto contratoDto) {
        return this.contratoRepository.guardarContrato(contratoDto);
    }

    public ContratoDto modificarContrato(Long codigo, ModContratoDto modContratoDto) {
        return this.contratoRepository.modificarContrato(codigo, modContratoDto);
    }

    public void eliminarContrato(Long codigo) {
        this.contratoRepository.eliminarContrato(codigo);
    }
}
