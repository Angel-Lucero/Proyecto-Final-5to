package org.freelance.backend.dominio.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record HorasTareaDto(
        @NotNull(message = "Debe especificarse la cantidad de horas trabajadas")
        @Min(value = 1, message = "Las horas deben ser al menos 1")
        Integer horasTrabajadas
) {
}