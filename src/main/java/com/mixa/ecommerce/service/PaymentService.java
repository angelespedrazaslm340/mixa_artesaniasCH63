package com.mixa.ecommerce.service;


import com.mixa.ecommerce.model.Payment;
import com.mixa.ecommerce.model.PaymentStatus;
import java.util.List;
import java.util.Optional;

public interface PaymentService {

    // CRUD básico
    List<Payment> findAllPayments();
    Optional<Payment> findPaymentById(Long id);
    Payment savePayment(Payment payment);
    void deletePayment(Long id);

    // Métodos de búsqueda específicos
    List<Payment> findPaymentsByOrder(Long orderId);
    List<Payment> findPaymentsByStatus(PaymentStatus status);
    Payment findPaymentByTransactionId(String transactionId);

    // Métodos de negocio (los importantes para un e-commerce)
    Payment processPayment(Long orderId, Double amount, String paymentMethod);
    Payment processPayPalPayment(String paypalTransactionId, Double amount, Long orderId);
    Payment updatePaymentStatus(Long paymentId, PaymentStatus newStatus);
    boolean isPaymentCompleted(Long paymentId);
    Payment refundPayment(Long paymentId);

    // Métodos de validación y utilidad
    boolean existsByTransactionId(String transactionId);
    long countPaymentsByStatus(PaymentStatus status);
}