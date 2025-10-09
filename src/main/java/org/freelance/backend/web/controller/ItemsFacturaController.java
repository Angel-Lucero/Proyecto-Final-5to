package org.freelance.backend.web.controller;

import org.freelance.backend.dominio.exception.ItemsFacturaNoExisteException;
import org.freelance.backend.dominio.repository.ItemsFacturaRepository;
import org.freelance.backend.persistence.crud.CrudItemFacturaEntity;
import org.freelance.backend.persistence.entity.ItemFacturaEntity;
import org.freelance.backend.web.mapper.ItemFacturaMapper;
import org.freelance.backend.dominio.dto.ModItemFacturaDto;
import org.freelance.backend.dominio.dto.ItemFacturaDto;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ItemsFacturaEntityRepository implements ItemsFacturaRepository {

    private final CrudItemFacturaEntity crudItemFactura;
    private final ItemFacturaMapper itemFacturaMapper;

    public ItemsFacturaEntityRepository(CrudItemFacturaEntity crudItemFactura, ItemFacturaMapper itemFacturaMapper) {
        this.crudItemFactura = crudItemFactura;
        this.itemFacturaMapper = itemFacturaMapper;
    }

    @Override
    public List<ItemFacturaDto> obtenerTodoItemsFactura() {
        return itemFacturaMapper.toDto((List<ItemFacturaEntity>) crudItemFactura.findAll());
    }

    @Override
    public ItemFacturaDto obtenerItemsFacturaPorCodigo(Long codigo) {
        return obtenerItemFacturaPorCodigo(codigo);
    }

    @Override
    public ItemFacturaDto guardarItemsFactura(ItemFacturaDto itemFacturaDto) {
        return guardarItemFactura(itemFacturaDto);
    }

    @Override
    public ItemFacturaDto modificarItemsFactura(Long codigo, ModItemFacturaDto itemFacturaDto) {
        return modificarItbemFactura(codigo, itemFacturaDto);
    }

    @Override
    public void eliminarItemsFactura(Long codigo) {
        eliminarItemFactura(codigo);
    }

    @Override
    public ItemFacturaDto obtenerItemFacturaPorCodigo(Long codigo) {
        ItemFacturaEntity itemFacturaEntity = crudItemFactura.findById(codigo)
                .orElseThrow(() -> new ItemsFacturaNoExisteException("El item de factura con código " + codigo + " no existe."));
        return itemFacturaMapper.toDto(itemFacturaEntity);
    }

    @Override
    public ItemFacturaDto guardarItemFactura(ItemFacturaDto itemFacturaDto) {
        ItemFacturaEntity itemFacturaEntity = itemFacturaMapper.toEntity(itemFacturaDto);
        ItemFacturaEntity savedEntity = crudItemFactura.save(itemFacturaEntity);
        return itemFacturaMapper.toDto(savedEntity);
    }

    @Override
    public ItemFacturaDto modificarItbemFactura(Long codigo, ModItemFacturaDto modItemFacturaDto) {
        ItemFacturaEntity itemFacturaEntity = crudItemFactura.findById(codigo)
                .orElseThrow(() -> new ItemsFacturaNoExisteException("El item de factura con código " + codigo + " no existe."));

        itemFacturaMapper.updateEntityFromModDto(modItemFacturaDto, itemFacturaEntity);
        ItemFacturaEntity updatedEntity = crudItemFactura.save(itemFacturaEntity);
        return itemFacturaMapper.toDto(updatedEntity);
    }

    @Override
    public void eliminarItemFactura(Long codigo) {
        if (!crudItemFactura.existsById(codigo)) {
            throw new ItemsFacturaNoExisteException("El item de factura con código " + codigo + " no existe.");
        }
        crudItemFactura.deleteById(codigo);
    }
}