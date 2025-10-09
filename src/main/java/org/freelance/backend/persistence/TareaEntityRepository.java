package org.freelance.backend.persistence;

import org.freelance.backend.dominio.dto.ModTareaDto;
import org.freelance.backend.dominio.dto.TareaDto;
import org.freelance.backend.dominio.exception.TareaNoExisteException;
import org.freelance.backend.dominio.exception.TareaYaExisteException;
import org.freelance.backend.dominio.repository.TareaRepository;
import org.freelance.backend.persistence.crud.CrudTareaEntity;
import org.freelance.backend.persistence.entity.TareaEntity;
import org.freelance.backend.web.mapper.TareaMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TareaEntityRepository implements TareaRepository {

    private final CrudTareaEntity crudTarea;
    private final TareaMapper tareaMapper;

    public TareaEntityRepository(CrudTareaEntity crudTarea, TareaMapper tareaMapper) {
        this.crudTarea = crudTarea;
        this.tareaMapper = tareaMapper;
    }

    @Override
    public List<TareaDto> obtenerTodoTarea() {
        return this.tareaMapper.toDto((List<TareaEntity>) this.crudTarea.findAll());
    }

    @Override
    public TareaDto obtenerTareaPorCodigo(Long codigo) {
        TareaEntity tareaEntity = this.crudTarea.findById(codigo)
                .orElseThrow(() -> new TareaNoExisteException(codigo.toString()));
        return this.tareaMapper.toDto(tareaEntity);
    }

    @Override
    public TareaDto guardarTarea(TareaDto tareaDto) {
        if (this.crudTarea.findByTitulo(tareaDto.titulo()).isPresent()) {
            throw new TareaYaExisteException(tareaDto.titulo());
        }
        TareaEntity tareaEntity = this.tareaMapper.toEntity(tareaDto);
        this.crudTarea.save(tareaEntity);
        return this.tareaMapper.toDto(tareaEntity);
    }

    @Override
    public TareaDto modificarTarea(Long codigo, ModTareaDto modTareaDto) {
        TareaEntity tareaEntity = this.crudTarea.findById(codigo)
                .orElseThrow(() -> new TareaNoExisteException(codigo.toString()));

        this.tareaMapper.updateEntityFromModDto(modTareaDto, tareaEntity);
        this.crudTarea.save(tareaEntity);
        return this.tareaMapper.toDto(tareaEntity);
    }

    @Override
    public void eliminarTarea(Long codigo) {
        TareaEntity tareaEntity = this.crudTarea.findById(codigo)
                .orElseThrow(() -> new TareaNoExisteException(codigo.toString()));
        this.crudTarea.deleteById(tareaEntity.getId());
    }
}