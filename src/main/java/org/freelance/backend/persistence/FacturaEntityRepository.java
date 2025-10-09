package org.freelance.backend.persistence;

import org.freelance.backend.dominio.dto.ModFacturaDto;
import org.freelance.backend.dominio.dto.FacturaDto;
import org.freelance.backend.dominio.exception.FacturaNoExisteException;
import org.freelance.backend.dominio.exception.FacturaYaExisteException;
import org.freelance.backend.dominio.repository.FacturaRepository;
import org.freelance.backend.persistence.crud.CrudFacturaEntity;
import org.freelance.backend.persistence.entity.FacturaEntity;
import org.freelance.backend.web.mapper.FacturaMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FacturaEntityRepository implements FacturaRepository {

    private final CrudFacturaEntity crudFactura;
    private final FacturaMapper facturaMapper;

    public FacturaEntityRepository(CrudFacturaEntity crudFactura, FacturaMapper facturaMapper) {
        this.crudFactura = crudFactura;
        this.facturaMapper = facturaMapper;
    }

    @Override
    public List<FacturaDto> obtenerTodoFactura() {
        return this.facturaMapper.toDto((List<FacturaEntity>) this.crudFactura.findAll());
    }

    @Override
    public FacturaDto obtenerFacturaPorCodigo(Long codigo) {
        FacturaEntity facturaEntity = this.crudFactura.findById(codigo)
                .orElseThrow(() -> new FacturaNoExisteException(codigo.toString()));
        return this.facturaMapper.toDto(facturaEntity);
    }

    @Override
    public FacturaDto guardarFactura(FacturaDto facturaDto) {
        if (this.crudFactura.findByNumeroFactura(facturaDto.invoiceNumber()).isPresent()) {
            throw new FacturaYaExisteException(facturaDto.invoiceNumber());
        }
        FacturaEntity facturaEntity = this.facturaMapper.toEntity(facturaDto);
        this.crudFactura.save(facturaEntity);
        return this.facturaMapper.toDto(facturaEntity);
    }

    @Override
    public FacturaDto modificarFactura(Long codigo, ModFacturaDto modFacturaDto) {
        FacturaEntity facturaEntity = this.crudFactura.findById(codigo)
                .orElseThrow(() -> new FacturaNoExisteException(codigo.toString()));

        this.facturaMapper.updateEntityFromModDto(modFacturaDto, facturaEntity);
        this.crudFactura.save(facturaEntity);
        return this.facturaMapper.toDto(facturaEntity);
    }

    @Override
    public void eliminarFactura(Long codigo) {
        FacturaEntity facturaEntity = this.crudFactura.findById(codigo)
                .orElseThrow(() -> new FacturaNoExisteException(codigo.toString()));
        this.crudFactura.deleteById(facturaEntity.getId());
    }
}