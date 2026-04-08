package com.poultry.backend.service;

import com.poultry.backend.entity.User;
import com.poultry.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection (Spring auto-wires this)
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // REGISTER USER
    public User registerUser(User user) {

        // Check duplicate phone
        userRepository.findByPhone(user.getPhone()).ifPresent(u -> {
            throw new RuntimeException("Phone already registered");
        });

        // Check duplicate email (if provided)
        if (user.getEmail() != null) {
            userRepository.findByEmail(user.getEmail()).ifPresent(u -> {
                throw new RuntimeException("Email already registered");
            });
        }

        // Hash password
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));

        // Default fields
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user.setStatus("ACTIVE");
        user.setIsPhoneVerified(false);
        user.setIsEmailVerified(false);

        return userRepository.save(user);
    }

    // GET USER BY ID
    public User getUserById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // DELETE USER
    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }
}