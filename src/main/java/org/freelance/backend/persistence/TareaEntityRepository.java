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
        if (this.crudTarea.findByTitulo(tareaDto.title()).isPresent()) {
            throw new TareaYaExisteException(tareaDto.title());
        }
        TareaEntity tareaEntity = this.tareaMapper.toEntity(tareaDto);
        TareaEntity savedEntity = this.crudTarea.save(tareaEntity);
        return this.tareaMapper.toDto(savedEntity);
    }

    @Override
    public TareaDto modificarTarea(Long codigo, ModTareaDto modTareaDto) {
        TareaEntity tareaEntity = this.crudTarea.findById(codigo)
                .orElseThrow(() -> new TareaNoExisteException(codigo.toString()));

        this.tareaMapper.updateEntityFromModDto(modTareaDto, tareaEntity);
        TareaEntity updatedEntity = this.crudTarea.save(tareaEntity);
        return this.tareaMapper.toDto(updatedEntity);
    }

    @Override
    public void eliminarTarea(Long codigo) {
        TareaEntity tareaEntity = this.crudTarea.findById(codigo)
                .orElseThrow(() -> new TareaNoExisteException(codigo.toString()));
        this.crudTarea.deleteById(tareaEntity.getId());
    }

    @Override
    public TareaDto registrarHoras(Long tareaId, Integer horasTrabajadas) {
        TareaEntity tarea = crudTarea.findById(tareaId)
                .orElseThrow(() -> new TareaNoExisteException(tareaId.toString()));

        int nuevasHoras = tarea.getHorasReales() + horasTrabajadas;
        tarea.setHorasReales(nuevasHoras);
        tarea.setUltimaActualizacionHoras(java.time.LocalDateTime.now());
        tarea.setSobrepasoHoras(
                tarea.getHorasEstimadas() != null && nuevasHoras > tarea.getHorasEstimadas()
        );

        TareaEntity actualizada = crudTarea.save(tarea);
        return tareaMapper.toDto(actualizada);
    }

}