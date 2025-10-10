package org.freelance.backend.dominio.service;

import jakarta.transaction.Transactional;
import org.freelance.backend.dominio.ProjectStatus;
import org.freelance.backend.dominio.TaskStatus;
import org.freelance.backend.persistence.crud.CrudClienteEntity;
import org.freelance.backend.persistence.crud.CrudFacturaEntity;
import org.freelance.backend.persistence.crud.CrudFreelancerEntity;
import org.freelance.backend.persistence.crud.CrudProyectoEntity;
import org.freelance.backend.persistence.crud.CrudTareaEntity;
import org.freelance.backend.persistence.entity.ClienteEntity;
import org.freelance.backend.persistence.entity.FacturaEntity;
import org.freelance.backend.persistence.entity.FreelancerEntity;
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

    @Autowired
    private CrudFreelancerEntity freelancerRepository;

    @Autowired
    private CrudClienteEntity clienteRepository;

    @Autowired
    private CrudFacturaEntity facturaRepository;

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

    public Map<String, Object> obtenerAlertasFreelancer(Long freelancerId) {
        FreelancerEntity freelancer = freelancerRepository.findById(freelancerId)
                .orElseThrow(() -> new RuntimeException("Freelancer no encontrado con ID: " + freelancerId));

        LocalDateTime ahora = LocalDateTime.now();

        List<TareaEntity> tareasFreelancer = tareaRepository.findByFreelancerId(freelancerId);

        List<TareaEntity> tareasProximas = tareasFreelancer.stream()
                .filter(tarea -> tarea.getFechaFin() != null &&
                        tarea.getFechaFin().isAfter(ahora) &&
                        tarea.getFechaFin().isBefore(ahora.plusDays(7)) &&
                        !tarea.getEstado().equals(TaskStatus.COMPLETED))
                .collect(Collectors.toList());

        List<TareaEntity> tareasSobrepasadas = tareasFreelancer.stream()
                .filter(TareaEntity::getSobrepasoHoras)
                .collect(Collectors.toList());

        List<ProyectoEntity> proyectosConAlertas = tareasFreelancer.stream()
                .map(TareaEntity::getProyecto)
                .distinct()
                .filter(ProyectoEntity::getTieneAlertas)
                .collect(Collectors.toList());

        Map<String, Object> alertas = new HashMap<>();
        alertas.put("freelancerId", freelancer.getId());
        alertas.put("nombre", freelancer.getNombre());
        alertas.put("email", freelancer.getEmail());

        alertas.put("tareasProximasVencer", mapearTareasProximas(tareasProximas));
        alertas.put("tareasSobrepasadas", mapearTareasSobrepasadasFreelancer(tareasSobrepasadas));
        alertas.put("proyectosConAlertas", mapearProyectosAlertasFreelancer(proyectosConAlertas));

        alertas.put("resumen", Map.of(
                "totalTareasProximas", tareasProximas.size(),
                "totalTareasSobrepasadas", tareasSobrepasadas.size(),
                "totalProyectosConAlertas", proyectosConAlertas.size()
        ));

        return alertas;
    }

    public Map<String, Object> obtenerAlertasCliente(Long clienteId) {
        ClienteEntity cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + clienteId));

        LocalDateTime ahora = LocalDateTime.now();

        List<ProyectoEntity> proyectosCliente = proyectoRepository.findByClienteId(clienteId);

        List<ProyectoEntity> proyectosProximos = proyectosCliente.stream()
                .filter(proyecto -> proyecto.getFechaLimite().isAfter(ahora) &&
                        proyecto.getFechaLimite().isBefore(ahora.plusDays(7)) &&
                        !proyecto.getEstado().equals(ProjectStatus.COMPLETED))
                .collect(Collectors.toList());

        List<ProyectoEntity> proyectosVencidos = proyectosCliente.stream()
                .filter(proyecto -> proyecto.getFechaLimite().isBefore(ahora) &&
                        !proyecto.getEstado().equals(ProjectStatus.COMPLETED))
                .collect(Collectors.toList());

        List<FacturaEntity> facturasPendientes = facturaRepository.findByClienteIdAndEstadoIn(
                clienteId, List.of("PENDING", "OVERDUE", "PARTIALLY_PAID"));

        Map<String, Object> alertas = new HashMap<>();
        alertas.put("clienteId", cliente.getId());
        alertas.put("empresa", cliente.getEmpresa());
        alertas.put("nombre", cliente.getNombre());
        alertas.put("email", cliente.getEmail());

        alertas.put("proyectosProximosVencer", mapearProyectosAlertas(proyectosProximos, "PROXIMO_VENCIMIENTO"));
        alertas.put("proyectosVencidos", mapearProyectosAlertas(proyectosVencidos, "PROYECTO_VENCIDO"));
        alertas.put("facturasPendientes", mapearFacturasPendientes(facturasPendientes));

        alertas.put("resumen", Map.of(
                "totalProyectosProximos", proyectosProximos.size(),
                "totalProyectosVencidos", proyectosVencidos.size(),
                "totalFacturasPendientes", facturasPendientes.size(),
                "totalProyectosActivos", proyectosCliente.size()
        ));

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
            map.put("estado", proyecto.getEstado());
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
            map.put("proyectoId", tarea.getProyecto().getId());
            map.put("tipoAlerta", "SOBREPASO_HORAS");
            return map;
        }).collect(Collectors.toList());
    }

    private List<Map<String, Object>> mapearTareasProximas(List<TareaEntity> tareas) {
        return tareas.stream().map(tarea -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", tarea.getId());
            map.put("titulo", tarea.getTitulo());
            map.put("fechaLimite", tarea.getFechaFin());
            map.put("estado", tarea.getEstado());
            map.put("proyectoNombre", tarea.getProyecto().getTitulo());
            map.put("proyectoId", tarea.getProyecto().getId());
            map.put("diasRestantes", ChronoUnit.DAYS.between(LocalDateTime.now(), tarea.getFechaFin()));
            map.put("tipoAlerta", "TAREA_PROXIMA_VENCER");
            return map;
        }).collect(Collectors.toList());
    }

    private List<Map<String, Object>> mapearTareasSobrepasadasFreelancer(List<TareaEntity> tareas) {
        return tareas.stream().map(tarea -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", tarea.getId());
            map.put("titulo", tarea.getTitulo());
            map.put("horasEstimadas", tarea.getHorasEstimadas());
            map.put("horasReales", tarea.getHorasReales());
            map.put("diferencia", tarea.getHorasReales() - tarea.getHorasEstimadas());
            map.put("porcentajeSobrepaso", ((tarea.getHorasReales() - tarea.getHorasEstimadas()) * 100.0) / tarea.getHorasEstimadas());
            map.put("proyectoNombre", tarea.getProyecto().getTitulo());
            map.put("proyectoId", tarea.getProyecto().getId());
            map.put("tipoAlerta", "SOBREPASO_HORAS");
            return map;
        }).collect(Collectors.toList());
    }

    private List<Map<String, Object>> mapearProyectosAlertasFreelancer(List<ProyectoEntity> proyectos) {
        return proyectos.stream().map(proyecto -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", proyecto.getId());
            map.put("titulo", proyecto.getTitulo());
            map.put("fechaLimite", proyecto.getFechaLimite());
            map.put("clienteNombre", proyecto.getCliente().getNombre());
            map.put("progreso", proyecto.getProgreso());
            map.put("alertasActivas", proyecto.getAlertasActivas());
            map.put("estado", proyecto.getEstado());
            map.put("tipoAlerta", "PROYECTO_CON_ALERTAS");
            return map;
        }).collect(Collectors.toList());
    }

    private List<Map<String, Object>> mapearFacturasPendientes(List<FacturaEntity> facturas) {
        return facturas.stream().map(factura -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", factura.getId());
            map.put("numeroFactura", factura.getNumeroFactura());
            map.put("fechaEmision", factura.getFechaEmision());
            map.put("fechaVencimiento", factura.getFechaVencimiento());
            map.put("total", factura.getTotal());
            map.put("estado", factura.getEstado());
            map.put("tipo", factura.getTipo());
            map.put("proyectoNombre", factura.getProyecto().getTitulo());
            map.put("proyectoId", factura.getProyecto().getId());

            if (factura.getFechaVencimiento().isBefore(LocalDateTime.now()) &&
                    !factura.getEstado().equals("PAID")) {
                map.put("tipoAlerta", "FACTURA_VENCIDA");
                map.put("diasVencidos", ChronoUnit.DAYS.between(factura.getFechaVencimiento(), LocalDateTime.now()));
            } else {
                map.put("tipoAlerta", "FACTURA_PENDIENTE");
                map.put("diasRestantes", ChronoUnit.DAYS.between(LocalDateTime.now(), factura.getFechaVencimiento()));
            }

            return map;
        }).collect(Collectors.toList());
    }
}