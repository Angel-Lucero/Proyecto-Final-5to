package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.ProyectoEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudProyectoEntity extends CrudRepository<ProyectoEntity, Long> {
    Optional<ProyectoEntity> findByTitulo(String titulo);
}