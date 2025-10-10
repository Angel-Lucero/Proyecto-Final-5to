package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.TaskStatus;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class TaskStatusMapper {

    @Named("stringToTaskStatus")
    public TaskStatus stringToTaskStatus(String estado) {
        if (estado == null) return null;
        try {
            return TaskStatus.valueOf(estado.toUpperCase());
        } catch (IllegalArgumentException e) {
            return switch (estado.toUpperCase()) {
                case "PENDIENTE" -> TaskStatus.PENDING;
                case "EN_PROGRESO", "ENPROGRESO" -> TaskStatus.IN_PROGRESS;
                case "EN_REVISION", "ENREVISION" -> TaskStatus.IN_REVIEW;
                case "COMPLETADA" -> TaskStatus.COMPLETED;
                case "BLOQUEADA" -> TaskStatus.BLOCKED;
                case "CANCELADA" -> TaskStatus.CANCELLED;
                default -> throw new IllegalArgumentException("Valor de estado desconocido: " + estado);
            };
        }
    }

    @Named("taskStatusToString")
    public String taskStatusToString(TaskStatus estado) {
        if (estado == null) return null;
        return estado.name();
    }
}