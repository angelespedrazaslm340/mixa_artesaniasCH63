package com.mixa.ecommerce.service;

import lombok.AllArgsConstructor;

import com.mixa.ecommerce.dto.RegisterRequest;
import com.mixa.ecommerce.model.User;
import com.mixa.ecommerce.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/*
 Service de usuarios

 @Service → indica a Spring que esta clase contiene lógica de negocio
 @AllArgsConstructor → Lombok genera automáticamente el constructor
 para inyectar UserRepository y PasswordEncoder
*/
@Service
@AllArgsConstructor
public class UserService {

    // Repositorio para acceder a la tabla user
    private final UserRepository userRepository;

    // Se usa para encriptar contraseñas antes de guardarlas
    private final PasswordEncoder passwordEncoder;

    // ── Agregar usuario ────────────────────────────────────────────────────────
    public User addUser(RegisterRequest request) {

        User user = new User();

        user.setName(request.name());
        user.setLastName(request.lastName());
        user.setEmail(request.email());

        // CORRECCIÓN:
        // la contraseña nunca se guarda en texto plano
        user.setPassword(passwordEncoder.encode(request.password()));

        user.setPhoneNumber(request.phoneNumber());
        user.setArtesano(request.isArtesano());

        // valores por defecto
        user.setStaff(false);
        user.setActive(true);

        return userRepository.save(user);
    }

    // ── Validar login ──────────────────────────────────────────────────────────
    public boolean validateUser(User user) {

        // buscamos usuario por email
        Optional<User> optionalUser = userRepository.findByEmail(user.getEmail());

        if (optionalUser.isEmpty()) {
            throw new IllegalArgumentException("Los datos ingresados no son correctos");
        }

        // compara contraseña enviada con la guardada encriptada
        return passwordEncoder.matches(
                user.getPassword(),
                optionalUser.get().getPassword()
        );
    }

    // ── Obtener todos los usuarios ─────────────────────────────────────────────
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ── Obtener usuario por ID ─────────────────────────────────────────────────
    public User getUserById(Integer id) {

        return userRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException(
                        "El usuario con el id " + id + " no existe"
                )
        );
    }

    // ── Eliminar usuario por ID ────────────────────────────────────────────────
    public User deleteUserById(Integer id) {

        Optional<User> optionalUser = userRepository.findById(id);

        if (optionalUser.isEmpty()) {
            throw new IllegalArgumentException(
                    "El usuario con el id " + id + " no existe"
            );
        }

        userRepository.deleteById(id);

        return optionalUser.get();
    }

    // ── Actualizar usuario por ID ──────────────────────────────────────────────
    public User updateUserById(Integer id, User updatedUser) {

        User originalUser = userRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException(
                        "El usuario con el id " + id + " no existe"
                )
        );

        if (updatedUser.getName() != null)
            originalUser.setName(updatedUser.getName());

        if (updatedUser.getLastName() != null)
            originalUser.setLastName(updatedUser.getLastName());

        if (updatedUser.getEmail() != null)
            originalUser.setEmail(updatedUser.getEmail());

        if (updatedUser.getPassword() != null)
            originalUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));

        if (updatedUser.getPhoneNumber() != null)
            originalUser.setPhoneNumber(updatedUser.getPhoneNumber());

        return userRepository.save(originalUser);
    }

}