package org.freelance.backend.dominio.dto;


import jakarta.validation.constraints.*;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record ModFreelancerDto(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        String name,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El formato del email no es válido")
        String email,

        @NotBlank(message = "El teléfono es obligatorio")
        @Pattern(regexp = "^[+]?502[\\s\\-]?[1-9][0-9]{3}[\\s\\-]?[0-9]{4}$|^[+]?502[0-9]{8}$",
                message = "El formato del teléfono guatemalteco no es válido. Ejemplos: +502 1234 5678, 50212345678")
        String phone,

        @NotBlank(message = "Las habilidades son obligatorias")
        @Size(max = 500, message = "Las habilidades no pueden exceder 500 caracteres")
        String skills,

        @NotNull(message = "La tarifa por hora es obligatoria")
        @DecimalMin(value = "0.0", inclusive = false, message = "La tarifa por hora debe ser mayor a 0")
        BigDecimal hourlyRate
) {}
