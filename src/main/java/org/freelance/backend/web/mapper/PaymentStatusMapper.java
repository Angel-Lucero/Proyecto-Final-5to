package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.PaymentStatus;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class PaymentStatusMapper {

    @Named("stringToPaymentStatus")
    public PaymentStatus stringToPaymentStatus(String estado) {
        if (estado == null) return null;
        return switch (estado.toUpperCase()) {
            case "PENDIENTE" -> PaymentStatus.PENDING;
            case "PAGADO" -> PaymentStatus.PAID;
            case "ATRASADO" -> PaymentStatus.OVERDUE;
            case "CANCELADO" -> PaymentStatus.CANCELLED;
            case "REEMBOLSADO" -> PaymentStatus.REFUNDED;
            case "PARCIALMENTE_PAGADO" -> PaymentStatus.PARTIALLY_PAID;
            default -> null;
        };
    }

    @Named("paymentStatusToString")
    public String paymentStatusToString(PaymentStatus estado) {
        if (estado == null) return null;
        return switch (estado) {
            case PENDING -> "PENDIENTE";
            case PAID -> "PAGADO";
            case OVERDUE -> "ATRASADO";
            case CANCELLED -> "CANCELADO";
            case REFUNDED -> "REEMBOLSADO";
            case PARTIALLY_PAID -> "PARCIALMENTE_PAGADO";
        };
    }
}