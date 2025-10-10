package org.freelance.backend.web.mapper;

import org.freelance.backend.dominio.PaymentStatus;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class PaymentStatusMapper {

    @Named("stringToPaymentStatus")
    public PaymentStatus stringToPaymentStatus(String estado) {
        if (estado == null) return null;
        try {
            return PaymentStatus.valueOf(estado.toUpperCase());
        } catch (IllegalArgumentException e) {
            return switch (estado.toUpperCase()) {
                case "PENDIENTE" -> PaymentStatus.PENDING;
                case "PAGADO" -> PaymentStatus.PAID;
                case "ATRASADO" -> PaymentStatus.OVERDUE;
                case "CANCELADO" -> PaymentStatus.CANCELLED;
                case "REEMBOLSADO" -> PaymentStatus.REFUNDED;
                case "PARCIALMENTE_PAGADO" -> PaymentStatus.PARTIALLY_PAID;
                default -> throw new IllegalArgumentException("Valor de estado desconocido: " + estado);
            };
        }
    }

    @Named("paymentStatusToString")
    public String paymentStatusToString(PaymentStatus estado) {
        if (estado == null) return null;
        return estado.name();
    }
}