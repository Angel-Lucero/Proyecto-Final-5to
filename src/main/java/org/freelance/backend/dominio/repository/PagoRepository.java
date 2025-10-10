package org.freelance.backend.dominio.repository;

import org.freelance.backend.dominio.dto.ModPagoDto;
import org.freelance.backend.dominio.dto.PagoDto;

import java.util.List;

public interface PagoRepository {
    List<PagoDto> obtenerTodoPago();
    PagoDto obtenerPagoPorCodigo(Long codigo);
    PagoDto guardarPago(PagoDto pagoDto);
    PagoDto modificarPago(Long codigo, ModPagoDto pagoDto);
    void eliminarPago(Long codigo);
}