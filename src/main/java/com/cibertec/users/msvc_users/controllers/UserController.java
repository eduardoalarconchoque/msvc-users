package com.cibertec.users.msvc_users.controllers;

// src/main/java/com/cibertec/users/controllers/UserController.java

import com.cibertec.users.msvc_users.models.User;
import com.cibertec.users.msvc_users.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Value("${server.port}")
    private String serverPort;

    @GetMapping
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        // Asigna el puerto a cada objeto User antes de devolverlo
        return users.stream().peek(user -> user.setPort(serverPort)).collect(Collectors.toList());
    }
}