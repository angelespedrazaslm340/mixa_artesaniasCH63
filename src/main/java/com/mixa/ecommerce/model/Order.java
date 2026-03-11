package com.mixa.ecommerce.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "`order`") // ⚠ order es palabra reservada en SQL, por eso usamos backticks
@Setter
@Getter
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false, name = "order_id")
    private Long orderId;

    // FK hacia User
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private User client;

    @Column(nullable = false, name = "placement_time", columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime placementTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "order_status")
    private OrderStatus orderStatus = OrderStatus.Pendiente;

    @Column(nullable = false, name = "order_total")
    private BigDecimal orderTotal = BigDecimal.ZERO;

    @Column(nullable = false, name = "delivery_address_snapshot", columnDefinition = "TEXT")
    private String deliveryAddressSnapshot;

    // ✅ CORRECCIÓN: orderId debe ser Long (no Integer)
    public Order(Long orderId, User client, LocalDateTime placementTime, OrderStatus orderStatus,
                 BigDecimal orderTotal, String deliveryAddressSnapshot) {
        this.orderId = orderId;
        this.client = client;
        this.placementTime = placementTime;
        this.orderStatus = orderStatus;
        this.orderTotal = orderTotal;
        this.deliveryAddressSnapshot = deliveryAddressSnapshot;
    }
}