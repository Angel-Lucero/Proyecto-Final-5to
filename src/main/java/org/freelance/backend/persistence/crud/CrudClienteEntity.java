package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.ClienteEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudClienteEntity extends CrudRepository<ClienteEntity, Long> {
    Optional<ClienteEntity> findByEmail(String email);
}