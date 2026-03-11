package com.mixa.ecommerce.repository;

import com.mixa.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    // CORRECCIÓN:
    // el ID de User es Integer, no Long.
    // Si se deja Long generará errores al hacer consultas.

    Optional<User> findByEmail(String email);

}