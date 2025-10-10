package org.freelance.backend.dominio.service;

import org.freelance.backend.dominio.dto.ProyectoDto;
import org.freelance.backend.dominio.dto.ModProyectoDto;
import org.freelance.backend.dominio.repository.ProyectoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProyectoService {
    private final ProyectoRepository proyectoRepository;

    public ProyectoService(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    public List<ProyectoDto> obtenerTodoProyectos() {
        return this.proyectoRepository.obtenerTodoProyectos();
    }

    public ProyectoDto obtenerProyectoPorCodigo(Long codigo) {
        return this.proyectoRepository.obtenerProyectoPorCodigo(codigo);
    }

    public ProyectoDto guardarProyecto(ProyectoDto proyectoDto) {
        return this.proyectoRepository.guardarProyecto(proyectoDto);
    }

    public ProyectoDto modificarProyecto(Long codigo, ModProyectoDto modProyectoDto) {
        return this.proyectoRepository.modificarProyecto(codigo, modProyectoDto);
    }

    public void eliminarProyecto(Long codigo) {
        this.proyectoRepository.eliminarProyecto(codigo);
    }
}


