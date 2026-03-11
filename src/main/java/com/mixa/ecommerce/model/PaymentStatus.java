package com.mixa.ecommerce.model;

public enum PaymentStatus {
    PENDING("Pendiente", "El pago está en proceso"),
    COMPLETED("Completado", "El pago fue exitoso"),
    FAILED("Fallido", "El pago no pudo procesarse"),
    REFUNDED("Reembolsado", "El dinero fue devuelto"),
    CANCELLED("Cancelado", "El pago fue cancelado");

    private final String displayName;
    private final String description;

    PaymentStatus(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}