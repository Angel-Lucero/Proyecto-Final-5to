package org.freelance.backend.dominio.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import org.freelance.backend.dominio.PaymentMethod;
import org.freelance.backend.dominio.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ModPagoDto(
        @NotNull(message = "El monto es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El monto debe ser mayor a 0")
        BigDecimal amount,

        @NotNull(message = "El método de pago es obligatorio")
        PaymentMethod method,

        @NotNull(message = "La fecha de vencimiento es obligatoria")
        @Future(message = "La fecha de vencimiento debe ser en el futuro")
        LocalDateTime dueDate,

        @NotNull(message = "El estado es obligatorio")
        PaymentStatus status,

        String notes,

        @NotNull(message = "El ID del proyecto es obligatorio")
        Long projectId,

        @NotNull(message = "El ID del cliente es obligatorio")
        Long clientId,

        Long invoiceId
) {
}
