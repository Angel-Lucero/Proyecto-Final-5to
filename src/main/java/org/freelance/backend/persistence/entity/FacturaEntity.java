package org.freelance.backend.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.freelance.backend.dominio.InvoiceType;
import org.freelance.backend.dominio.InvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "facturas")
@Data
public class FacturaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroFactura;
    private LocalDateTime fechaEmision;
    private LocalDateTime fechaVencimiento;
    private BigDecimal subtotal;
    private BigDecimal impuestos;
    private BigDecimal total;
    private String notas;

    @Enumerated(EnumType.STRING)
    private InvoiceStatus estado;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "varchar(20) default 'PROFORMA'")
    private InvoiceType tipo = InvoiceType.PROFORMA;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id")
    private ProyectoEntity proyecto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL)
    private List<PagoEntity> pagos = new ArrayList<>();

    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL)
    private List<ItemFacturaEntity> items = new ArrayList<>();
}