package com.mixa.ecommerce.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(
        name = "order_details",
        uniqueConstraints = @UniqueConstraint(columnNames = {"order_id", "product_id"})
)
@Setter
@Getter
@NoArgsConstructor
public class OrderDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false, name = "order_details_id")
    private Long orderDetailsId;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false, name = "quantity")
    private Integer quantity;

    @Column(nullable = false, name = "unitary_price")
    private BigDecimal unitaryPrice;

    // ✅ CORRECCIÓN: orderDetailsId debe ser Long
    public OrderDetails(Long orderDetailsId, Order order, Product product,
                        Integer quantity, BigDecimal unitaryPrice) {
        this.orderDetailsId = orderDetailsId;
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.unitaryPrice = unitaryPrice;
    }
}