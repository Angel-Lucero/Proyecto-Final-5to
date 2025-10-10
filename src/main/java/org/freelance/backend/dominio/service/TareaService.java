package org.freelance.backend.dominio.service;

import org.freelance.backend.dominio.dto.ModTareaDto;
import org.freelance.backend.dominio.dto.TareaDto;
import org.freelance.backend.dominio.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TareaService {
    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<TareaDto> obtenerTodoTarea() {
        return this.tareaRepository.obtenerTodoTarea();
    }

    public TareaDto obtenerTareaPorCodigo(Long codigo) {
        return this.tareaRepository.obtenerTareaPorCodigo(codigo);
    }

    public TareaDto guardarTarea(TareaDto tareaDto) {
        return this.tareaRepository.guardarTarea(tareaDto);
    }

    public TareaDto modificarTarea(Long codigo, ModTareaDto modTareaDto) {
        return this.tareaRepository.modificarTarea(codigo, modTareaDto);
    }

    public void eliminarTarea(Long codigo) {
        this.tareaRepository.eliminarTarea(codigo);
    }
}