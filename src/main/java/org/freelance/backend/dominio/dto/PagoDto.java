package org.freelance.backend.dominio.dto;

import org.freelance.backend.dominio.PaymentMethod;
import org.freelance.backend.dominio.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagoDto(
        Long id,
        String invoiceNumber,
        BigDecimal amount,
        PaymentStatus status,
        PaymentMethod method,
        LocalDateTime dueDate,
        LocalDateTime paymentDate,
        String notes,
        Long projectId,
        Long clientId,
        Long invoiceId,
        String projectTitle,
        String clientName
) {
}
