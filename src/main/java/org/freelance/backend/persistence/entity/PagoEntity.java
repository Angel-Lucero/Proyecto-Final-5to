package org.freelance.backend.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.freelance.backend.dominio.PaymentMethod;
import org.freelance.backend.dominio.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagos")
@Data
public class PagoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroFactura;
    private BigDecimal monto;

    @Enumerated(EnumType.STRING)
    private PaymentStatus estado;

    @Enumerated(EnumType.STRING)
    private PaymentMethod metodo;

    private LocalDateTime fechaVencimiento;
    private LocalDateTime fechaPago;
    private String notas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id")
    private ProyectoEntity proyecto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factura_id")
    private FacturaEntity factura;
}