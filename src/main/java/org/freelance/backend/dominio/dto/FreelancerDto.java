package org.freelance.backend.dominio.dto;

import java.math.BigDecimal;

public record FreelancerDto(
        Long id,
        String name,
        String email,
        String phone,
        String skills,
        BigDecimal hourlyRate
) {
}
