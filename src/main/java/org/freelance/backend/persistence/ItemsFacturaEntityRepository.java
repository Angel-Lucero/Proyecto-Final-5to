package org.freelance.backend.persistence;

import org.freelance.backend.dominio.exception.ItemsFacturaNoExisteException;
import org.freelance.backend.dominio.repository.ItemsFacturaRepository;
import org.freelance.backend.persistence.crud.CrudItemFacturaEntity;
import org.freelance.backend.persistence.entity.ItemFacturaEntity;
import org.freelance.backend.persistence.entity.FacturaEntity; // ✅ NUEVO IMPORT
import org.freelance.backend.persistence.entity.TareaEntity;   // ✅ NUEVO IMPORT
import org.freelance.backend.web.mapper.ItemFacturaMapper;
import org.freelance.backend.dominio.dto.ModItemFacturaDto;
import org.freelance.backend.dominio.dto.ItemFacturaDto;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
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
    public List<ItemFacturaDto> obtenerTodosItemsFactura() {
        return itemFacturaMapper.toDto((List<ItemFacturaEntity>) crudItemFactura.findAll());
    }

    @Override
    public ItemFacturaDto obtenerItemsFacturaPorCodigo(Long codigo) {
        ItemFacturaEntity itemFacturaEntity = crudItemFactura.findById(codigo)
                .orElseThrow(() -> new ItemsFacturaNoExisteException("El item de factura con código " + codigo + " no existe."));
        return itemFacturaMapper.toDto(itemFacturaEntity);
    }

    @Override
    public ItemFacturaDto guardarItemsFactura(ItemFacturaDto itemFacturaDto) {
        ItemFacturaEntity itemFacturaEntity = itemFacturaMapper.toEntity(itemFacturaDto);

        if (itemFacturaDto.invoiceId() != null) {
            FacturaEntity factura = new FacturaEntity();
            factura.setId(itemFacturaDto.invoiceId());
            itemFacturaEntity.setFactura(factura);
        }

        if (itemFacturaDto.taskId() != null) {
            TareaEntity tarea = new TareaEntity();
            tarea.setId(itemFacturaDto.taskId());
            itemFacturaEntity.setTarea(tarea);
        }

        ItemFacturaEntity savedEntity = crudItemFactura.save(itemFacturaEntity);
        return itemFacturaMapper.toDto(savedEntity);
    }

    @Override
    public ItemFacturaDto modificarItemsFactura(Long codigo, ModItemFacturaDto modItemFacturaDto) {
        ItemFacturaEntity itemFacturaEntity = crudItemFactura.findById(codigo)
                .orElseThrow(() -> new ItemsFacturaNoExisteException("El item de factura con código " + codigo + " no existe."));

        itemFacturaMapper.updateEntityFromModDto(modItemFacturaDto, itemFacturaEntity);

        if (modItemFacturaDto.taskId() != null) {
            TareaEntity tarea = new TareaEntity();
            tarea.setId(modItemFacturaDto.taskId());
            itemFacturaEntity.setTarea(tarea);
        }

        ItemFacturaEntity updatedEntity = crudItemFactura.save(itemFacturaEntity);
        return itemFacturaMapper.toDto(updatedEntity);
    }

    @Override
    public void eliminarItemsFactura(Long codigo) {
        if (!crudItemFactura.existsById(codigo)) {
            throw new ItemsFacturaNoExisteException("El item de factura con código " + codigo + " no existe.");
        }
        crudItemFactura.deleteById(codigo);
    }
}