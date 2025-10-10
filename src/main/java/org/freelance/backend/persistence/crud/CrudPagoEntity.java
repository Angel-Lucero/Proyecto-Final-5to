package org.freelance.backend.persistence.crud;

import org.freelance.backend.dominio.PaymentStatus;
import org.freelance.backend.persistence.entity.PagoEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CrudPagoEntity extends CrudRepository<PagoEntity, Long> {
    Optional<PagoEntity> findByNumeroFactura(String numeroFactura);
    List<PagoEntity> findByEstado(PaymentStatus estado);
    List<PagoEntity> findByProyectoId(Long proyectoId);
    List<PagoEntity> findByClienteId(Long clienteId);
    List<PagoEntity> findByFacturaId(Long facturaId);
}