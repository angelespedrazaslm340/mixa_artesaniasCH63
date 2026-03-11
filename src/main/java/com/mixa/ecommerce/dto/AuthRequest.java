package com.mixa.ecommerce.dto;

public record AuthRequest(
        String email,
        String password
) {}