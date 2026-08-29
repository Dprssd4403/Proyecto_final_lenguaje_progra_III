package com.example.proyectoFinal.codehub.service;

import com.example.proyectoFinal.codehub.model.User;
import com.example.proyectoFinal.codehub.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String registrarUsuario(User user) {
        // Validar parámetros completos (campos vacíos o nulos)
        if (user.getUsername() == null || user.getUsername().isBlank() ||
                user.getEmail() == null || user.getEmail().isBlank() ||
                user.getPassword() == null || user.getPassword().isBlank()) {
            return "Todos los campos (usuario, correo y contraseña) son obligatorios.";
        }

        // Validar si el usuario ya existe
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return "El nombre de usuario ya está en uso.";
        }

        // Validar si el correo electrónico ya existe
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return "Ya existe una cuenta registrada con este correo electrónico.";
        }

        // Encriptar contraseña y guardar
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return "SUCCESS";
    }
}