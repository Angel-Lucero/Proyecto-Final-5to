package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.ItemFacturaEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudItemFacturaEntity extends CrudRepository<ItemFacturaEntity, Long> {
    Optional<ItemFacturaEntity> findByDescripcion(String descripcion);
}