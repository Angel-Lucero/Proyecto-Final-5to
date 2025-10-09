package org.freelance.backend.dominio.dto;

import java.math.BigDecimal;

public record ItemFacturaDto(
        Long id,
        String description,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice,
        Long invoiceId,
        Long taskId,
        String taskTitle
) {
}
