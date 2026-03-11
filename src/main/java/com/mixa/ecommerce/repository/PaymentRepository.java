package com.mixa.ecommerce.repository;

import com.mixa.ecommerce.model.Payment;
import com.mixa.ecommerce.model.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Métodos de búsqueda básicos
    List<Payment> findByOrderOrderId(Long orderId);

    List<Payment> findByPaymentStatus(PaymentStatus status);

    Payment findByPaypalTransactionId(String transactionId);

    List<Payment> findByPaymentTimestampBetween(LocalDateTime start, LocalDateTime end);

    // Métodos de conteo
    long countByPaymentStatus(PaymentStatus status);

    // Verificar si existe
    boolean existsByPaypalTransactionId(String transactionId);

    // Eliminar por orden
    void deleteByOrderOrderId(Long orderId);
}