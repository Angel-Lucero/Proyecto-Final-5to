package org.freelance.backend.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.freelance.backend.dominio.ContractStatus;
import org.freelance.backend.dominio.ContractType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "contratos")
@Data
public class ContratoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroContrato;
    private String terminos;

    @Enumerated(EnumType.STRING)
    private ContractType tipo;

    @Enumerated(EnumType.STRING)
    private ContractStatus estado;

    private BigDecimal montoAcordado;
    private LocalDateTime fechaFirma;
    private LocalDateTime fechaFin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id")
    private ProyectoEntity proyecto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "freelancer_id")
    private FreelancerEntity freelancer;
}