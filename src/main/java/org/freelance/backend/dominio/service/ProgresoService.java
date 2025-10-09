package org.freelance.backend.dominio.service;

import jakarta.transaction.Transactional;
import org.freelance.backend.persistence.crud.CrudProyectoEntity;
import org.freelance.backend.persistence.crud.CrudTareaEntity;
import org.freelance.backend.persistence.entity.ProyectoEntity;
import org.freelance.backend.persistence.entity.TareaEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ProgresoService {

    @Autowired
    private CrudTareaEntity tareaRepository;

    @Autowired
    private CrudProyectoEntity proyectoRepository;

    public void calcularProgresoProyecto(Long proyectoId) {
        List<TareaEntity> tareas = tareaRepository.findByProyectoId(proyectoId);

        if (tareas.isEmpty()) return;

        long totalTareas = tareas.size();
        long tareasCompletadas = tareas.stream()
                .filter(t -> t.getEstado().name().equals("COMPLETED"))
                .count();

        double progreso = (double) tareasCompletadas / totalTareas * 100;

        ProyectoEntity proyecto = proyectoRepository.findById(proyectoId).orElseThrow();
        proyecto.setProgreso(progreso);
        proyecto.setUltimoCalculoProgreso(LocalDateTime.now());

        actualizarAlertasProyecto(proyecto, progreso, totalTareas, tareasCompletadas);

        proyectoRepository.save(proyecto);
    }

    private void actualizarAlertasProyecto(ProyectoEntity proyecto, double progreso, long totalTareas, long completadas) {
        List<String> alertas = new ArrayList<>();

        if (progreso < 50 && proyecto.getFechaLimite().isBefore(LocalDateTime.now().plusDays(7))) {
            alertas.add("BAJO_PROGRESO");
        }

        if (proyecto.getFechaLimite().isBefore(LocalDateTime.now()) && progreso < 100) {
            alertas.add("PROYECTO_ATRASADO");
        }

        proyecto.setTieneAlertas(!alertas.isEmpty());
        proyecto.setAlertasActivas(String.join(",", alertas));
    }

    public Double obtenerProgreso(Long proyectoId) {
        return proyectoRepository.findById(proyectoId)
                .map(ProyectoEntity::getProgreso)
                .orElse(0.0);
    }
}