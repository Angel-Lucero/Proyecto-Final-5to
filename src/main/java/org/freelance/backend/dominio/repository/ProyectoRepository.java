package org.freelance.backend.dominio.repository;

import org.freelance.backend.dominio.dto.ModProyectoDto;
import org.freelance.backend.dominio.dto.ProyectoDto;

import java.util.List;

public interface ProyectoRepository {
    List<ProyectoDto> obtenerTodoProyectos();
    ProyectoDto obtenerProyectoPorCodigo(Long codigo);
    ProyectoDto guardarProyecto(ProyectoDto proyectoDto);
    ProyectoDto modificarProyecto(Long codigo, ModProyectoDto pedidoDto);
    void eliminarProyecto(Long codigo);
}
