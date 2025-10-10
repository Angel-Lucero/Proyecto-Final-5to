package org.freelance.backend.persistence;

import org.freelance.backend.dominio.dto.ContratoDto;
import org.freelance.backend.dominio.dto.ModContratoDto;
import org.freelance.backend.dominio.exception.ContratoNoExisteException;
import org.freelance.backend.dominio.exception.ContratoYaExisteException;
import org.freelance.backend.dominio.repository.ContratoRepository;
import org.freelance.backend.persistence.crud.CrudContratoEntity;
import org.freelance.backend.persistence.entity.ContratoEntity;
import org.freelance.backend.web.mapper.ContratoMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ContratoEntityRepository implements ContratoRepository {

    private final CrudContratoEntity crudContrato;
    private final ContratoMapper contratoMapper;

    public ContratoEntityRepository(CrudContratoEntity crudContrato, ContratoMapper contratoMapper) {
        this.crudContrato = crudContrato;
        this.contratoMapper = contratoMapper;
    }

    @Override
    public List<ContratoDto> obtenerTodoContratos() {
        return this.contratoMapper.toDto((List<ContratoEntity>) this.crudContrato.findAll());
    }

    @Override
    public ContratoDto obtenerContratoPorCodigo(Long codigo) {
        ContratoEntity contratoEntity = this.crudContrato.findById(codigo)
                .orElseThrow(() -> new ContratoNoExisteException(codigo.toString()));
        return this.contratoMapper.toDto(contratoEntity);
    }

    @Override
    public ContratoDto guardarContrato(ContratoDto contratoDto) {
        if (this.crudContrato.findFirstByNumeroContrato(contratoDto.contractNumber()).isPresent()) {
            throw new ContratoYaExisteException(contratoDto.contractNumber());
        }

        ContratoEntity contratoEntity = this.contratoMapper.toEntity(contratoDto);
        ContratoEntity contratoGuardado = this.crudContrato.save(contratoEntity);
        return this.contratoMapper.toDto(contratoGuardado);
    }

    @Override
    public ContratoDto modificarContrato(Long codigo, ModContratoDto modContratoDto) {
        ContratoEntity contratoEntity = this.crudContrato.findById(codigo)
                .orElseThrow(() -> new ContratoNoExisteException(codigo.toString()));

        this.contratoMapper.updateEntityFromModDto(modContratoDto, contratoEntity);
        ContratoEntity contratoActualizado = this.crudContrato.save(contratoEntity);
        return this.contratoMapper.toDto(contratoActualizado);
    }

    @Override
    public void eliminarContrato(Long codigo) {
        ContratoEntity contratoEntity = this.crudContrato.findById(codigo)
                .orElseThrow(() -> new ContratoNoExisteException(codigo.toString()));
        this.crudContrato.deleteById(contratoEntity.getId());
    }
}