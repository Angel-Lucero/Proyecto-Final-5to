package org.freelance.backend.dominio.dto;

public record ClienteDto(
        Long id,
        String name,
        String email,
        String phone,
        String company,
        String address
) {
}
