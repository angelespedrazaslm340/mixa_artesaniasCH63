package com.mixa.ecommerce.controller;

import com.mixa.ecommerce.service.UserService;
import lombok.AllArgsConstructor;
import com.mixa.ecommerce.model.User;
import com.mixa.ecommerce.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/users") // http://localhost:8080/api/users
@AllArgsConstructor

public class UserController {
    private final UserService userService;

    @GetMapping
    public List<User> getAllUser() {
        return userService.getAllUsers();
    }

    @GetMapping(path = "/{userId}")
    public User getUserById(@PathVariable Integer userId) {

        // CORRECCIÓN:
        // se cambió Long → Integer para coincidir con el modelo y repository
        return userService.getUserById(userId);
    }

    @PostMapping(path = "/login")
    public boolean loginUser(@RequestBody User user) {

        // valida usuario y contraseña
        return userService.validateUser(user);
    }

    @DeleteMapping(path = "/{userId}")
    public User deleteUserById(@PathVariable Integer userId) {
        return userService.deleteUserById(userId);
    }

    @PutMapping(path = "/{userId}")
    public User updateUserById(@PathVariable Integer userId, @RequestBody User user) {
        return userService.updateUserById(userId, user);
    }
}

