package com.mixa.ecommerce.service;

import com.mixa.ecommerce.model.Review;
import com.mixa.ecommerce.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    // Inyección por constructor (mejor práctica)
    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    // Obtener todas las reviews
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    // Obtener review por ID
    public Optional<Review> getReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    // Crear nueva review
    public Review createReview(Review review) {
        return reviewRepository.save(review);
    }

    // Eliminar review
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

}