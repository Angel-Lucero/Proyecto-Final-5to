package org.freelance.backend.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "freelancers")
@Data
public class FreelancerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String email;
    private String telefono;
    private String habilidades;
    private BigDecimal tarifaPorHora;

    @OneToMany(mappedBy = "freelancer", cascade = CascadeType.ALL)
    private List<ContratoEntity> contratos = new ArrayList<>();

    @OneToMany(mappedBy = "freelancer", cascade = CascadeType.ALL)
    private List<TareaEntity> tareas = new ArrayList<>();
}