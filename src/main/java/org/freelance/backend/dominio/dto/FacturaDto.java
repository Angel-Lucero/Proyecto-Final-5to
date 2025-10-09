package org.freelance.backend.dominio.dto;

import org.freelance.backend.dominio.InvoiceType;
import org.freelance.backend.dominio.InvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record FacturaDto(
        Long id,
        String invoiceNumber,
        LocalDateTime issueDate,
        LocalDateTime dueDate,
        BigDecimal subtotal,
        BigDecimal tax,
        BigDecimal total,
        String notes,
        InvoiceStatus status,
        InvoiceType type,
        Long projectId,
        Long clientId,
        String projectTitle,
        String clientName,
        List<ItemFacturaDto> items
) {
}
