package org.freelance.backend.dominio.service;

import lombok.RequiredArgsConstructor;
import org.freelance.backend.dominio.ProjectStatus;
import org.freelance.backend.dominio.TaskStatus;
import org.freelance.backend.persistence.crud.CrudProyectoEntity;
import org.freelance.backend.persistence.entity.ProyectoEntity;
import org.freelance.backend.persistence.entity.TareaEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectoProgresoService {

    private final CrudProyectoEntity proyectoCrudRepository;

    @Scheduled(fixedRate = 3600000)
    public void recalcularProgresoAutomaticamente() {
        List<ProyectoEntity> proyectos = proyectoCrudRepository.findAll();

        for (ProyectoEntity proyecto : proyectos) {
            calcularProgresoProyecto(proyecto);
        }
    }

    public ProyectoEntity calcularProgresoProyecto(ProyectoEntity proyecto) {
        List<TareaEntity> tareas = proyecto.getTareas();

        if (tareas == null || tareas.isEmpty()) {
            proyecto.setProgreso(0.0);
            proyecto.setTieneAlertas(false);
            proyecto.setAlertasActivas(null);
            return proyectoCrudRepository.save(proyecto);
        }

        long total = tareas.size();
        long completadas = tareas.stream()
                .filter(t -> t.getEstado() == TaskStatus.COMPLETED)
                .count();

        double progreso = (completadas * 100.0) / total;
        proyecto.setProgreso(progreso);
        proyecto.setUltimoCalculoProgreso(LocalDateTime.now());

        boolean retrasado = LocalDateTime.now().isAfter(proyecto.getFechaLimite()) && progreso < 100.0;
        proyecto.setTieneAlertas(retrasado);

        if (retrasado) {
            proyecto.setAlertasActivas("⚠ Proyecto atrasado respecto a la fecha límite.");
            proyecto.setEstado(ProjectStatus.IN_PROGRESS);
        } else if (progreso >= 100.0) {
            proyecto.setEstado(ProjectStatus.COMPLETED);
            proyecto.setAlertasActivas(null);
        } else {
            proyecto.setEstado(ProjectStatus.IN_PROGRESS);
            proyecto.setAlertasActivas(null);
        }

        return proyectoCrudRepository.save(proyecto);
    }

    public ProyectoEntity obtenerProgresoProyecto(Long proyectoId) {
        ProyectoEntity proyecto = proyectoCrudRepository.findById(proyectoId)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));
        return calcularProgresoProyecto(proyecto);
    }
}