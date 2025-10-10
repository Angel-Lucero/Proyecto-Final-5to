package org.freelance.backend.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.freelance.backend.dominio.ProjectStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "proyectos")
@Data
public class ProyectoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private ProjectStatus estado;

    private LocalDateTime fechaInicio;
    private LocalDateTime fechaLimite;
    private BigDecimal presupuesto;

    private Double progreso = 0.0;
    private LocalDateTime ultimoCalculoProgreso;
    private Boolean tieneAlertas = false;
    private String alertasActivas;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<TareaEntity> tareas = new ArrayList<>();

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<ContratoEntity> contratos = new ArrayList<>();

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<PagoEntity> pagos = new ArrayList<>();

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<FacturaEntity> facturas = new ArrayList<>();
}