package org.freelance.backend.persistence.crud;


import org.freelance.backend.dominio.ProjectStatus;
import org.freelance.backend.persistence.entity.ProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public interface CrudProyectoEntity extends JpaRepository<ProyectoEntity, Long> {
    List<ProyectoEntity> findByFechaLimiteBetween(LocalDateTime start, LocalDateTime end);
    List<ProyectoEntity> findByFechaLimiteBefore(LocalDateTime fecha);
    List<ProyectoEntity> findByTieneAlertas(Boolean tieneAlertas);
    Optional<ProyectoEntity> findByTitulo(String titulo);
    List<ProyectoEntity> findByClienteId(Long clienteId);

    default List<ProyectoEntity> findByTieneAlertasTrue() {
        return findByTieneAlertas(true);
    }

    default List<ProyectoEntity> findByFechaLimiteBeforeAndEstadoNot(LocalDateTime fecha, ProjectStatus estado) {
        List<ProyectoEntity> proyectos = findByFechaLimiteBefore(fecha);
        return proyectos.stream()
                .filter(p -> p.getEstado() != estado)
                .collect(Collectors.toList());
    }
}