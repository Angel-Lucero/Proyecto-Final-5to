package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.ContractStatus;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class ContractStatusMapper {

    @Named("stringToContractStatus")
    public ContractStatus stringToContractStatus(String estado) {
        if (estado == null) return null;
        return switch (estado.toUpperCase()) {
            case "ACTIVO" -> ContractStatus.ACTIVE;
            case "COMPLETADO" -> ContractStatus.COMPLETED;
            case "SUSPENDIDO" -> ContractStatus.SUSPENDED;
            case "CANCELADO" -> ContractStatus.CANCELLED;
            case "EN_NEGOCIACION" -> ContractStatus.UNDER_NEGOTIATION;
            default -> null;
        };
    }

    @Named("contractStatusToString")
    public String contractStatusToString(ContractStatus estado) {
        if (estado == null) return null;
        return switch (estado) {
            case ACTIVE -> "ACTIVO";
            case COMPLETED -> "COMPLETADO";
            case SUSPENDED -> "SUSPENDIDO";
            case CANCELLED -> "CANCELADO";
            case UNDER_NEGOTIATION -> "EN_NEGOCIACION";
        };
    }
}