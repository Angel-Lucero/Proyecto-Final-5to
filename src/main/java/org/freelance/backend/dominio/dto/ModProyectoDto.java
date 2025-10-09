package org.freelance.backend.dominio.dto;

import jakarta.validation.constraints.*;
import org.freelance.backend.dominio.ProjectStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ModProyectoDto(
        @NotBlank(message = "El título es obligatorio")
        @Size(min = 2, max = 200, message = "El título debe tener entre 2 y 200 caracteres")
        String title,

        @NotBlank(message = "La descripción es obligatoria")
        @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
        String description,

        @NotNull(message = "La fecha de inicio es obligatoria")
        @FutureOrPresent(message = "La fecha de inicio debe ser hoy o en el futuro")
        LocalDateTime startDate,

        @NotNull(message = "La fecha límite es obligatoria")
        @Future(message = "La fecha límite debe ser en el futuro")
        LocalDateTime deadline,

        @NotNull(message = "El presupuesto es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El presupuesto debe ser mayor a 0")
        BigDecimal budget,

        @NotNull(message = "El ID del cliente es obligatorio")
        Long clientId,

        @NotNull(message = "El estado es obligatorio")
        ProjectStatus status
) {}