package org.freelance.backend.persistence;

import org.freelance.backend.dominio.dto.ModPagoDto;
import org.freelance.backend.dominio.dto.PagoDto;
import org.freelance.backend.dominio.exception.PagoNoExisteException;
import org.freelance.backend.dominio.exception.PagoYaExisteException;
import org.freelance.backend.dominio.repository.PagoRepository;
import org.freelance.backend.persistence.crud.CrudPagoEntity;
import org.freelance.backend.persistence.entity.PagoEntity;
import org.freelance.backend.web.mapper.PagoMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PagoEntityRepository implements PagoRepository {

    private final CrudPagoEntity crudPago;
    private final PagoMapper pagoMapper;

    public PagoEntityRepository(CrudPagoEntity crudPago, PagoMapper pagoMapper) {
        this.crudPago = crudPago;
        this.pagoMapper = pagoMapper;
    }

    @Override
    public List<PagoDto> obtenerTodoPago() {
        return this.pagoMapper.toDto((List<PagoEntity>) this.crudPago.findAll());
    }

    @Override
    public PagoDto obtenerPagoPorCodigo(Long codigo) {
        PagoEntity pagoEntity = this.crudPago.findById(codigo)
                .orElseThrow(() -> new PagoNoExisteException(codigo.toString()));
        return this.pagoMapper.toDto(pagoEntity);
    }

    @Override
    public PagoDto guardarPago(PagoDto pagoDto) {
        if (this.crudPago.findByNumeroFactura(pagoDto.invoiceNumber()).isPresent()) {
            throw new PagoYaExisteException(pagoDto.invoiceNumber());
        }
        PagoEntity pagoEntity = this.pagoMapper.toEntity(pagoDto);
        PagoEntity savedEntity = this.crudPago.save(pagoEntity);
        return this.pagoMapper.toDto(savedEntity);
    }

    @Override
    public PagoDto modificarPago(Long codigo, ModPagoDto modPagoDto) {
        PagoEntity pagoEntity = this.crudPago.findById(codigo)
                .orElseThrow(() -> new PagoNoExisteException(codigo.toString()));

        this.pagoMapper.updateEntityFromModDto(modPagoDto, pagoEntity);
        PagoEntity updatedEntity = this.crudPago.save(pagoEntity);
        return this.pagoMapper.toDto(updatedEntity);
    }

    @Override
    public void eliminarPago(Long codigo) {
        PagoEntity pagoEntity = this.crudPago.findById(codigo)
                .orElseThrow(() -> new PagoNoExisteException(codigo.toString()));
        this.crudPago.deleteById(pagoEntity.getId());
    }
}