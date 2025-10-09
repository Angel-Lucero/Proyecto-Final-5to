package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.ProjectStatus;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class ProjectStatusMapper {

    @Named("stringToProjectStatus")
    public ProjectStatus stringToProjectStatus(String estado) {
        if (estado == null) return null;
        return switch (estado.toUpperCase()) {
            case "PLANIFICADO" -> ProjectStatus.PLANNED;
            case "EN_PROGRESO" -> ProjectStatus.IN_PROGRESS;
            case "EN_REVISION" -> ProjectStatus.IN_REVIEW;
            case "COMPLETADO" -> ProjectStatus.COMPLETED;
            case "CANCELADO" -> ProjectStatus.CANCELLED;
            case "PAUSADO" -> ProjectStatus.PAUSED;
            default -> null;
        };
    }

    @Named("projectStatusToString")
    public String projectStatusToString(ProjectStatus estado) {
        if (estado == null) return null;
        return switch (estado) {
            case PLANNED -> "PLANIFICADO";
            case IN_PROGRESS -> "EN_PROGRESO";
            case IN_REVIEW -> "EN_REVISION";
            case COMPLETED -> "COMPLETADO";
            case CANCELLED -> "CANCELADO";
            case PAUSED -> "PAUSADO";
        };
    }
}