package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.ContratoEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudContratoEntity extends CrudRepository<ContratoEntity, Long> {
    Optional<ContratoEntity> findByNumeroContrato(String numeroContrato);
}
