package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.InvoiceStatus;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class InvoiceStatusMapper {

    @Named("stringToInvoiceStatus")
    public InvoiceStatus stringToInvoiceStatus(String estado) {
        if (estado == null) return null;
        return switch (estado.toUpperCase()) {
            case "BORRADOR" -> InvoiceStatus.DRAFT;
            case "PENDIENTE" -> InvoiceStatus.PENDING;
            case "PARCIALMENTE_PAGADA" -> InvoiceStatus.PARTIALLY_PAID;
            case "PAGADA" -> InvoiceStatus.PAID;
            case "ATRASADA" -> InvoiceStatus.OVERDUE;
            case "CANCELADA" -> InvoiceStatus.CANCELLED;
            case "REEMBOLSADA" -> InvoiceStatus.REFUNDED;
            default -> null;
        };
    }

    @Named("invoiceStatusToString")
    public String invoiceStatusToString(InvoiceStatus estado) {
        if (estado == null) return null;
        return switch (estado) {
            case DRAFT -> "BORRADOR";
            case PENDING -> "PENDIENTE";
            case PARTIALLY_PAID -> "PARCIALMENTE_PAGADA";
            case PAID -> "PAGADA";
            case OVERDUE -> "ATRASADA";
            case CANCELLED -> "CANCELADA";
            case REFUNDED -> "REEMBOLSADA";
        };
    }
}