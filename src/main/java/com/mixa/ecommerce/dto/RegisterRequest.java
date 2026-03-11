package com.mixa.ecommerce.dto;

public record RegisterRequest(
        String name,
        String lastName,
        String email,
        String password,
        String phoneNumber,
        boolean isArtesano
) {}