package org.freelance.backend.dominio.service;

import org.freelance.backend.dominio.dto.ModPagoDto;
import org.freelance.backend.dominio.dto.PagoDto;
import org.freelance.backend.dominio.repository.PagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoService {
    private final PagoRepository pagoRepository;

    public PagoService(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    public List<PagoDto> obtenerTodoPago() {
        return this.pagoRepository.obtenerTodoPago();
    }

    public PagoDto obtenerPagoPorCodigo(Long codigo) {
        return this.pagoRepository.obtenerPagoPorCodigo(codigo);
    }

    public PagoDto guardarPago(PagoDto pagoDto) {
        return this.pagoRepository.guardarPago(pagoDto);
    }

    public PagoDto modificarPago(Long codigo, ModPagoDto modPagoDto) {
        return this.pagoRepository.modificarPago(codigo, modPagoDto);
    }

    public void eliminarPago(Long codigo) {
        this.pagoRepository.eliminarPago(codigo);
    }
}