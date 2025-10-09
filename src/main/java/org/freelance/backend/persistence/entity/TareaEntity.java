package org.freelance.backend.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.freelance.backend.dominio.TaskStatus;

import java.time.LocalDateTime;

@Entity
@Table(name = "tareas")
@Data
public class TareaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private TaskStatus estado;

    private Integer horasEstimadas;
    private Integer horasReales;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id")
    private ProyectoEntity proyecto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "freelancer_id")
    private FreelancerEntity freelancer;
}