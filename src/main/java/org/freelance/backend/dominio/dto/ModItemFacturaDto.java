package org.freelance.backend.dominio.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ModItemFacturaDto(
        @NotBlank(message = "La descripción es obligatoria")
        @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
        String description,

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad debe ser al menos 1")
        Integer quantity,

        @NotNull(message = "El precio unitario es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El precio unitario debe ser mayor a 0")
        BigDecimal unitPrice,

        Long taskId
) {
}
