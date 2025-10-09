package org.freelance.backend.dominio.dto;

import org.freelance.backend.dominio.ContractStatus;
import org.freelance.backend.dominio.ContractType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ContratoDto(
        Long id,
        String contractNumber,
        String terms,
        ContractType type,
        ContractStatus status,
        BigDecimal agreedAmount,
        LocalDateTime signedDate,
        LocalDateTime endDate,
        Long projectId,
        Long freelancerId,
        String projectTitle,
        String freelancerName
) {
}
