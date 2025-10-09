package org.freelance.backend.dominio.service;

import jakarta.transaction.Transactional;
import org.freelance.backend.dominio.ProjectStatus;
import org.freelance.backend.persistence.crud.CrudProyectoEntity;
import org.freelance.backend.persistence.crud.CrudTareaEntity;
import org.freelance.backend.persistence.entity.ProyectoEntity;
import org.freelance.backend.persistence.entity.TareaEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class AlertaService {

    @Autowired
    private CrudProyectoEntity proyectoRepository;

    @Autowired
    private CrudTareaEntity tareaRepository;

    public Map<String, Object> obtenerAlertasSistema() {
        LocalDateTime ahora = LocalDateTime.now();

        List<ProyectoEntity> proyectosProximos = proyectoRepository
                .findByFechaLimiteBetween(ahora, ahora.plusDays(7));

        List<ProyectoEntity> proyectosVencidos = proyectoRepository
                .findByFechaLimiteBeforeAndEstadoNot(ahora, ProjectStatus.COMPLETED);

        List<TareaEntity> tareasSobrepasadas = tareaRepository.findBySobrepasoHoras(true);

        List<ProyectoEntity> proyectosConAlertas = proyectoRepository.findByTieneAlertas(true);

        Map<String, Object> alertas = new HashMap<>();
        alertas.put("proyectosProximos", mapearProyectosAlertas(proyectosProximos, "PROXIMO_VENCIMIENTO"));
        alertas.put("proyectosVencidos", mapearProyectosAlertas(proyectosVencidos, "PROYECTO_VENCIDO"));
        alertas.put("tareasSobrepasadas", mapearTareasSobrepasadas(tareasSobrepasadas));
        alertas.put("proyectosConAlertas", mapearProyectosAlertas(proyectosConAlertas, "ALERTA_ACTIVA"));
        alertas.put("fechaConsulta", ahora);

        return alertas;
    }

    private List<Map<String, Object>> mapearProyectosAlertas(List<ProyectoEntity> proyectos, String tipoAlerta) {
        return proyectos.stream().map(proyecto -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", proyecto.getId());
            map.put("titulo", proyecto.getTitulo());
            map.put("fechaLimite", proyecto.getFechaLimite());
            map.put("clienteNombre", proyecto.getCliente().getNombre());
            map.put("progreso", proyecto.getProgreso());
            map.put("tipoAlerta", tipoAlerta);
            map.put("alertasActivas", proyecto.getAlertasActivas());

            if (tipoAlerta.equals("PROXIMO_VENCIMIENTO")) {
                map.put("diasRestantes", ChronoUnit.DAYS.between(LocalDateTime.now(), proyecto.getFechaLimite()));
            } else if (tipoAlerta.equals("PROYECTO_VENCIDO")) {
                map.put("diasVencidos", ChronoUnit.DAYS.between(proyecto.getFechaLimite(), LocalDateTime.now()));
            }

            return map;
        }).collect(Collectors.toList());
    }

    private List<Map<String, Object>> mapearTareasSobrepasadas(List<TareaEntity> tareas) {
        return tareas.stream().map(tarea -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", tarea.getId());
            map.put("titulo", tarea.getTitulo());
            map.put("horasEstimadas", tarea.getHorasEstimadas());
            map.put("horasReales", tarea.getHorasReales());
            map.put("diferencia", tarea.getHorasReales() - tarea.getHorasEstimadas());
            map.put("proyectoNombre", tarea.getProyecto().getTitulo());
            map.put("tipoAlerta", "SOBREPASO_HORAS");
            return map;
        }).collect(Collectors.toList());
    }
}