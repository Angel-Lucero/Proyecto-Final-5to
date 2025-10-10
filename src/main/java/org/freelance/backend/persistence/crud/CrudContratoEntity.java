package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.ContratoEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;


public interface CrudContratoEntity extends CrudRepository<ContratoEntity, Long> {
    List<ContratoEntity> findByNumeroContrato(String numeroContrato);
    Optional<ContratoEntity> findFirstByNumeroContrato(String numeroContrato);

}
