package org.freelance.backend.dominio.service;

import org.freelance.backend.dominio.dto.ItemFacturaDto;
import org.freelance.backend.dominio.dto.ModItemFacturaDto;
import org.freelance.backend.dominio.repository.ItemsFacturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemsFacturaService {

    private final ItemsFacturaRepository itemsFacturaRepository;

    public ItemsFacturaService(ItemsFacturaRepository itemsFacturaRepository) {
        this.itemsFacturaRepository = itemsFacturaRepository;
    }

    public List<ItemFacturaDto> obtenerTodosItemsFactura() {
        return itemsFacturaRepository.obtenerTodosItemsFactura();
    }

    public ItemFacturaDto obtenerItemsFacturaPorCodigo(Long codigo) {
        return itemsFacturaRepository.obtenerItemsFacturaPorCodigo(codigo);
    }

    public ItemFacturaDto guardarItemsFactura(ItemFacturaDto itemsFacturaDto) {
        return itemsFacturaRepository.guardarItemsFactura(itemsFacturaDto);
    }

    public ItemFacturaDto modificarItemsFactura(Long codigo, ModItemFacturaDto modItemFacturaDto) {
        return itemsFacturaRepository.modificarItemsFactura(codigo, modItemFacturaDto);
    }

    public void eliminarItemsFactura(Long codigo) {
        itemsFacturaRepository.eliminarItemsFactura(codigo);
    }
}