package org.freelance.backend.dominio.dto;

import org.freelance.backend.dominio.TaskStatus;

import java.time.LocalDateTime;

public record TareaDto(
        Long id,
        String title,
        String description,
        TaskStatus status,
        Integer estimatedHours,
        Integer actualHours,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Long projectId,
        Long freelancerId,
        String projectTitle,
        String freelancerName
) {
}
