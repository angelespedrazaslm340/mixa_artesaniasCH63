package com.mixa.ecommerce.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {

    // PK existente en MySQL INT → Integer
    // CORRECCIÓN: el ID debe ser Integer porque la columna en MySQL es INT
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", unique = true, nullable = false)
    private Integer userId;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    // campo opcional en la base de datos
    @Column(name = "phone_number")
    private String phoneNumber;

    // indica si el usuario es artesano
    @Column(name = "is_artesano", nullable = false)
    private boolean isArtesano = false;

    // indica si es miembro del staff
    @Column(name = "is_staff", nullable = false)
    private boolean isStaff = false;

    // indica si la cuenta está activa
    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;

    // fecha de creación del usuario
    // CORRECCIÓN: se inicializa automáticamente al crear el registro
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}