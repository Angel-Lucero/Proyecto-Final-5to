package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.TaskStatus;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class TaskStatusMapper {

    @Named("stringToTaskStatus")
    public TaskStatus stringToTaskStatus(String estado) {
        if (estado == null) return null;
        return switch (estado.toUpperCase()) {
            case "PENDIENTE" -> TaskStatus.PENDING;
            case "EN_PROGRESO" -> TaskStatus.IN_PROGRESS;
            case "EN_REVISION" -> TaskStatus.IN_REVIEW;
            case "COMPLETADA" -> TaskStatus.COMPLETED;
            case "BLOQUEADA" -> TaskStatus.BLOCKED;
            case "CANCELADA" -> TaskStatus.CANCELLED;
            default -> null;
        };
    }

    @Named("taskStatusToString")
    public String taskStatusToString(TaskStatus estado) {
        if (estado == null) return null;
        return switch (estado) {
            case PENDING -> "PENDIENTE";
            case IN_PROGRESS -> "EN_PROGRESO";
            case IN_REVIEW -> "EN_REVISION";
            case COMPLETED -> "COMPLETADA";
            case BLOCKED -> "BLOQUEADA";
            case CANCELLED -> "CANCELADA";
        };
    }
}