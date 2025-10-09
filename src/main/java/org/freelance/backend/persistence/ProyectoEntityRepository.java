package org.freelance.backend.persistence;

import org.freelance.backend.dominio.dto.ModProyectoDto;
import org.freelance.backend.dominio.dto.ProyectoDto;
import org.freelance.backend.dominio.exception.ProyectoNoExisteException;
import org.freelance.backend.dominio.exception.ProyectoYaExisteException;
import org.freelance.backend.dominio.repository.ProyectoRepository;
import org.freelance.backend.persistence.crud.CrudProyectoEntity;
import org.freelance.backend.persistence.entity.ProyectoEntity;
import org.freelance.backend.web.mapper.ProyectoMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProyectoEntityRepository implements ProyectoRepository {

    private final CrudProyectoEntity crudProyecto;
    private final ProyectoMapper proyectoMapper;

    public ProyectoEntityRepository(CrudProyectoEntity crudProyecto, ProyectoMapper proyectoMapper) {
        this.crudProyecto = crudProyecto;
        this.proyectoMapper = proyectoMapper;
    }

    @Override
    public List<ProyectoDto> obtenerTodoProyectos() {
        return this.proyectoMapper.toDto((List<ProyectoEntity>) this.crudProyecto.findAll());
    }

    @Override
    public ProyectoDto obtenerProyectoPorCodigo(Long codigo) {
        ProyectoEntity proyectoEntity = this.crudProyecto.findById(codigo)
                .orElseThrow(() -> new ProyectoNoExisteException(codigo.toString()));
        return this.proyectoMapper.toDto(proyectoEntity);
    }

    @Override
    public ProyectoDto guardarProyecto(ProyectoDto proyectoDto) {
        if (this.crudProyecto.findByTitulo(proyectoDto.title()).isPresent()) {
            throw new ProyectoYaExisteException(proyectoDto.title());
        }
        ProyectoEntity proyectoEntity = this.proyectoMapper.toEntity(proyectoDto);
        this.crudProyecto.save(proyectoEntity);
        return this.proyectoMapper.toDto(proyectoEntity);
    }

    @Override
    public ProyectoDto modificarProyecto(Long codigo, ModProyectoDto modProyectoDto) {
        ProyectoEntity proyectoEntity = this.crudProyecto.findById(codigo)
                .orElseThrow(() -> new ProyectoNoExisteException(codigo.toString()));

        this.proyectoMapper.updateEntityFromModDto(modProyectoDto, proyectoEntity);
        this.crudProyecto.save(proyectoEntity);
        return this.proyectoMapper.toDto(proyectoEntity);
    }

    @Override
    public void eliminarProyecto(Long codigo) {
        ProyectoEntity proyectoEntity = this.crudProyecto.findById(codigo)
                .orElseThrow(() -> new ProyectoNoExisteException(codigo.toString()));
        this.crudProyecto.deleteById(proyectoEntity.getId());
    }
}

