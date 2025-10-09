package org.freelance.backend.dominio.repository;


import org.freelance.backend.dominio.dto.ItemFacturaDto;
import org.freelance.backend.dominio.dto.ModItemFacturaDto;

import java.util.List;

public interface ItemsFacturaRepository {
    List<ItemFacturaDto> obtenerTodoItemsFactura();
    ItemFacturaDto obtenerItemsFacturaPorCodigo(Long codigo);
    ItemFacturaDto guardarItemsFactura(ItemFacturaDto itemFacturaDto);
    ItemFacturaDto modificarItemsFactura(Long codigo, ModItemFacturaDto itemFacturaDto);
    void eliminarItemsFactura(Long codigo);
}