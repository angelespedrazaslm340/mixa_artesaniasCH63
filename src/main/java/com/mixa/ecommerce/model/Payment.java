package com.mixa.ecommerce.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
@Getter
@Setter
@NoArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id", unique = true, nullable = false)
    private Long paymentId;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(name = "paypal_transaction_id", unique = true)
    private String paypalTransactionId;

    @Column(nullable = false)
    private Double amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    private PaymentStatus paymentStatus;

    @Column(name = "payment_timestamp", nullable = false)
    private LocalDateTime paymentTimestamp;

    public Payment(String paypalTransactionId, Double amount,
                   PaymentStatus paymentStatus, LocalDateTime paymentTimestamp) {
        this.paypalTransactionId = paypalTransactionId;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        this.paymentTimestamp = paymentTimestamp;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}