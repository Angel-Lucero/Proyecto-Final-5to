package org.freelance.backend.dominio.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;


public record ModClienteDto(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        String name,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El formato del email no es válido")
        String email,

        @NotBlank(message = "El teléfono es obligatorio")
        @Pattern(regexp = "^[+]?502[\\s\\-]?[2-7][0-9]{3}[\\s\\-]?[0-9]{4}$",
                message = "El formato del teléfono guatemalteco no es válido. Ejemplo: +502 1234 5678")
        String phone,

        @NotBlank(message = "La empresa es obligatoria")
        @Size(min = 2, max = 100, message = "La empresa debe tener entre 2 y 100 caracteres")
        String company,

        @NotBlank(message = "La dirección es obligatoria")
        @Size(max = 255, message = "La dirección no puede exceder 255 caracteres")
        String address
) {}
