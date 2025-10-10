package org.freelance.backend.dominio.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.freelance.backend.dominio.ContractStatus;
import org.freelance.backend.dominio.ContractType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ModContratoDto(
        @NotBlank(message = "El número de contrato es obligatorio")
        @Size(max = 50, message = "El número de contrato no puede exceder 50 caracteres")
        String contractNumber,

        @NotBlank(message = "Los términos son obligatorios")
        @Size(max = 2000, message = "Los términos no pueden exceder 2000 caracteres")
        String terms,

        @NotNull(message = "El tipo de contrato es obligatorio")
        ContractType type,

        @NotNull(message = "El monto acordado es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El monto acordado debe ser mayor a 0")
        BigDecimal agreedAmount,

        @NotNull(message = "La fecha de firma es obligatoria")
        LocalDateTime signedDate,

        @NotNull(message = "El estado es obligatorio")
        ContractStatus status,

        @NotNull(message = "El ID del proyecto es obligatorio")
        Long projectId,

        @NotNull(message = "El ID del freelancer es obligatorio")
        Long freelancerId
) {
}
