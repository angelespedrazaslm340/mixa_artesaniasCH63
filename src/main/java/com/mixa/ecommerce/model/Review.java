package com.mixa.ecommerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;


@Entity
@Table(
        name = "review",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_client_details",
                        columnNames = {"client_id", "order_details_id"}
                )
        }
)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false, name = "review_id")
    private Long reviewId;

    @Column(nullable = false, columnDefinition = "TINYINT CHECK (score >= 1 AND score <= 5)")
    private int score;

    //comentario opcional
    @Column(columnDefinition = "TEXT")
    private String comment;

    @CreationTimestamp
    @Column(name = "review_timestamp", nullable = false, updatable = false)
    private LocalDateTime reviewTimestamp;

    // FK a User (cliente)
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private User client;

    // FK a OrderDetails
    @ManyToOne
    @JoinColumn(name = "order_details_id", nullable = false)
    private OrderDetails orderDetails;

}