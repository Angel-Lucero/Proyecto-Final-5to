package org.freelance.backend.dominio.repository;

import org.freelance.backend.dominio.dto.ModFacturaDto;
import org.freelance.backend.dominio.dto.FacturaDto;

import java.util.List;

public interface FacturaRepository {
    List<FacturaDto> obtenerTodoFactura();
    FacturaDto obtenerFacturaPorCodigo(Long codigo);
    FacturaDto guardarFactura(FacturaDto facturaDto);
    FacturaDto modificarFactura(Long codigo, ModFacturaDto facturaDto);
    void eliminarFactura(Long codigo);
}