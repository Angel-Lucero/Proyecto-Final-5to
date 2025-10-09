package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.TareaEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudTareaEntity extends CrudRepository<TareaEntity, Long> {
    Optional<TareaEntity> findByTitulo(String titulo);
}
