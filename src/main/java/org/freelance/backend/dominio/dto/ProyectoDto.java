package org.freelance.backend.dominio.dto;

import org.freelance.backend.dominio.ProjectStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProyectoDto(
        Long id,
        String title,
        String description,
        ProjectStatus status,
        LocalDateTime startDate,
        LocalDateTime deadline,
        BigDecimal budget,
        Long clientId,
        String clientName
) {
}
