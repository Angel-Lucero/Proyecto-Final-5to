package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.TareaEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CrudTareaEntity extends CrudRepository<TareaEntity, Long> {
    List<TareaEntity> findByProyectoId(Long proyectoId);
    List<TareaEntity> findBySobrepasoHoras(Boolean sobrepasoHoras);
    Optional<TareaEntity> findByTitulo(String titulo);
    List<TareaEntity> findByFreelancerId(Long freelancerId);

    default List<TareaEntity> findBySobrepasoHorasTrue() {
        return findBySobrepasoHoras(true);
    }
}