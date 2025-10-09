package org.freelance.backend.dominio.dto;

import jakarta.validation.constraints.*;
import org.freelance.backend.dominio.InvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ModFacturaDto(
        @NotBlank(message = "El número de factura es obligatorio")
        @Size(max = 50, message = "El número de factura no puede exceder 50 caracteres")
        String invoiceNumber,

        @NotNull(message = "La fecha de emisión es obligatoria")
        LocalDateTime issueDate,

        @NotNull(message = "La fecha de vencimiento es obligatoria")
        @Future(message = "La fecha de vencimiento debe ser en el futuro")
        LocalDateTime dueDate,

        @NotNull(message = "El estado es obligatorio")
        InvoiceStatus status,

        @NotNull(message = "El subtotal es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El subtotal debe ser mayor a 0")
        BigDecimal subtotal,

        @NotNull(message = "El impuesto es obligatorio")
        @DecimalMin(value = "0.0", message = "El impuesto no puede ser negativo")
        BigDecimal tax,

        String notes,

        @NotNull(message = "El ID del proyecto es obligatorio")
        Long projectId,

        @NotNull(message = "El ID del cliente es obligatorio")
        Long clientId
) {
}
