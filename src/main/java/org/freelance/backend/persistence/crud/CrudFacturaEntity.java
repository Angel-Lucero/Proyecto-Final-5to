package org.freelance.backend.persistence.crud;

import org.freelance.backend.persistence.entity.FacturaEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CrudFacturaEntity extends CrudRepository<FacturaEntity, Long> {
    Optional<FacturaEntity> findByNumeroFactura(String numeroFactura);
    List<FacturaEntity> findByClienteIdAndEstadoIn(Long clienteId, List<String> estados);

}