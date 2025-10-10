package org.freelance.backend.dominio.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.freelance.backend.dominio.TaskStatus;

import java.time.LocalDateTime;

public record ModTareaDto(
        @NotBlank(message = "El título es obligatorio")
        @Size(min = 2, max = 200, message = "El título debe tener entre 2 y 200 caracteres")
        String title,

        @NotBlank(message = "La descripción es obligatoria")
        @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
        String description,

        @NotNull(message = "Las horas estimadas son obligatorias")
        @Min(value = 1, message = "Las horas estimadas deben ser al menos 1")
        Integer estimatedHours,

        @NotNull(message = "La fecha de inicio es obligatoria")
        LocalDateTime startDate,

        @NotNull(message = "El estado es obligatorio")
        TaskStatus status,

        @NotNull(message = "El ID del proyecto es obligatorio")
        Long projectId,

        @NotNull(message = "El ID del freelancer es obligatorio")
        Long freelancerId
) {
}
