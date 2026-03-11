package com.mixa.ecommerce.controller;


import com.mixa.ecommerce.model.Payment;
import com.mixa.ecommerce.model.PaymentStatus;
import com.mixa.ecommerce.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController  // Indica que esta clase es un controlador REST
@RequestMapping("/api/payments")  // URL base para todos los endpoints
@CrossOrigin(origins = "*")  // Permite peticiones desde frontend (React, etc.)
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // ========== ENDPOINTS CRUD BÁSICOS ==========

    /**
     * GET /api/payments - Obtener todos los pagos
     */
    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        List<Payment> payments = paymentService.findAllPayments();
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }

    /**
     * GET /api/payments/{id} - Obtener un pago por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        return paymentService.findPaymentById(id)
                .map(payment -> new ResponseEntity<>(payment, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * POST /api/payments - Crear un nuevo pago
     */
    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment) {
        try {
            Payment newPayment = paymentService.savePayment(payment);
            return new ResponseEntity<>(newPayment, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * PUT /api/payments/{id} - Actualizar un pago existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<Payment> updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
        return paymentService.findPaymentById(id)
                .map(existingPayment -> {
                    payment.setPaymentId(id);
                    Payment updatedPayment = paymentService.savePayment(payment);
                    return new ResponseEntity<>(updatedPayment, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * DELETE /api/payments/{id} - Eliminar un pago
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        try {
            paymentService.deletePayment(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // ========== ENDPOINTS DE BÚSQUEDA ESPECÍFICA ==========

    /**
     * GET /api/payments/order/{orderId} - Buscar pagos por orden
     */
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Payment>> getPaymentsByOrder(@PathVariable Long orderId) {
        List<Payment> payments = paymentService.findPaymentsByOrder(orderId);
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }

    /**
     * GET /api/payments/status/{status} - Buscar pagos por estado
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Payment>> getPaymentsByStatus(@PathVariable PaymentStatus status) {
        List<Payment> payments = paymentService.findPaymentsByStatus(status);
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }

    /**
     * GET /api/payments/transaction/{transactionId} - Buscar por transacción PayPal
     */
    @GetMapping("/transaction/{transactionId}")
    public ResponseEntity<Payment> getPaymentByTransactionId(@PathVariable String transactionId) {
        Payment payment = paymentService.findPaymentByTransactionId(transactionId);
        if (payment != null) {
            return new ResponseEntity<>(payment, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // ========== ENDPOINTS DE NEGOCIO (E-COMMERCE) ==========

    /**
     * POST /api/payments/process - Procesar un pago genérico
     */
    @PostMapping("/process")
    public ResponseEntity<?> processPayment(
            @RequestParam Long orderId,
            @RequestParam Double amount,
            @RequestParam String paymentMethod) {
        try {
            Payment payment = paymentService.processPayment(orderId, amount, paymentMethod);
            return new ResponseEntity<>(payment, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Devolver un mensaje de error amigable
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * POST /api/payments/paypal/process - Procesar pago con PayPal
     */
    @PostMapping("/paypal/process")
    public ResponseEntity<?> processPayPalPayment(
            @RequestParam String transactionId,
            @RequestParam Double amount,
            @RequestParam Long orderId) {
        try {
            Payment payment = paymentService.processPayPalPayment(transactionId, amount, orderId);
            return new ResponseEntity<>(payment, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * PUT /api/payments/{id}/status - Actualizar estado del pago
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus status) {
        try {
            Payment payment = paymentService.updatePaymentStatus(id, status);
            return new ResponseEntity<>(payment, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * POST /api/payments/{id}/refund - Reembolsar un pago
     */
    @PostMapping("/{id}/refund")
    public ResponseEntity<?> refundPayment(@PathVariable Long id) {
        try {
            Payment payment = paymentService.refundPayment(id);
            return new ResponseEntity<>(payment, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * GET /api/payments/{id}/completed - Verificar si un pago está completado
     */
    @GetMapping("/{id}/completed")
    public ResponseEntity<Boolean> isPaymentCompleted(@PathVariable Long id) {
        boolean completed = paymentService.isPaymentCompleted(id);
        return new ResponseEntity<>(completed, HttpStatus.OK);
    }

    /**
     * GET /api/payments/stats/count - Estadísticas de pagos
     */
    @GetMapping("/stats/count")
    public ResponseEntity<Long> countPaymentsByStatus(@RequestParam PaymentStatus status) {
        long count = paymentService.countPaymentsByStatus(status);
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    /**
     * GET /api/payments/check-transaction/{transactionId} - Verificar si transacción existe
     */
    @GetMapping("/check-transaction/{transactionId}")
    public ResponseEntity<Boolean> checkTransactionExists(@PathVariable String transactionId) {
        boolean exists = paymentService.existsByTransactionId(transactionId);
        return new ResponseEntity<>(exists, HttpStatus.OK);
    }
}