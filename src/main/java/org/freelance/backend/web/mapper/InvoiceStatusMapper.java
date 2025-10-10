package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.InvoiceStatus;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class InvoiceStatusMapper {

    @Named("stringToInvoiceStatus")
    public InvoiceStatus stringToInvoiceStatus(String estado) {
        if (estado == null) return null;
        try {
            return InvoiceStatus.valueOf(estado.toUpperCase());
        } catch (IllegalArgumentException e) {
            return switch (estado.toUpperCase()) {
                case "PENDIENTE" -> InvoiceStatus.PENDING;
                case "PAGADO" -> InvoiceStatus.PAID;
                case "VENCIDO" -> InvoiceStatus.OVERDUE;
                case "CANCELADO" -> InvoiceStatus.CANCELLED;
                case "PARCIALMENTE_PAGADO" -> InvoiceStatus.PARTIALLY_PAID;
                default -> throw new IllegalArgumentException("Valor de estado desconocido: " + estado);
            };
        }
    }

    @Named("invoiceStatusToString")
    public String invoiceStatusToString(InvoiceStatus estado) {
        if (estado == null) return null;
        return estado.name();
    }
}