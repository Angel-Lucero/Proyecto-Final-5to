package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.PagoEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CrudPagoEntity extends CrudRepository<PagoEntity, Long> {
    Optional<PagoEntity> findByNumeroFactura(String numeroFactura);
}