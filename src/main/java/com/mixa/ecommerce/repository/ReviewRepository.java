package com.mixa.ecommerce.repository;

import com.mixa.ecommerce.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Buscar reviews de un cliente
    List<Review> findByClient_UserId(Integer userId);

    // Buscar reviews de un producto usando orderDetails
    List<Review> findByOrderDetails_OrderDetailsId(Long orderDetailsId);

}