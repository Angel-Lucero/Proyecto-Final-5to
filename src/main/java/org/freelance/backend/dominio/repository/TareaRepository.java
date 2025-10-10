package org.freelance.backend.dominio.repository;

import org.freelance.backend.dominio.dto.ModTareaDto;
import org.freelance.backend.dominio.dto.TareaDto;

import java.util.List;

public interface TareaRepository {
    List<TareaDto> obtenerTodoTarea();
    TareaDto obtenerTareaPorCodigo(Long codigo);
    TareaDto guardarTarea(TareaDto tareaDto);
    TareaDto modificarTarea(Long codigo, ModTareaDto tareaDto);
    void eliminarTarea(Long codigo);
    TareaDto registrarHoras(Long tareaId, Integer horasTrabajadas);
}
