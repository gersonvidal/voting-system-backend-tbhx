package com.gerson.voting_system.services.impl;

import org.springframework.stereotype.Service;

import com.gerson.voting_system.domain.dto.LoginRequest;
import com.gerson.voting_system.domain.dto.LoginResponse;
import com.gerson.voting_system.domain.dto.RegisterRequest;
import com.gerson.voting_system.domain.entities.User;
import com.gerson.voting_system.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public LoginResponse register(RegisterRequest request) {
        userRepository.findByUsername(request.username()).ifPresent(user -> {
            throw new IllegalArgumentException("Username already exists");
        });

        User newUser = new User();

        newUser.setUsername(request.username());
        newUser.setPassword(request.password());
        newUser.setImage(null);

        userRepository.save(newUser);
        return new LoginResponse(newUser.getId(), newUser.getUsername(), newUser.getRemainingVotes());
    }

    public LoginResponse login(LoginRequest request) {
        User existingUser = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (!existingUser.getPassword().equals(request.password())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        return new LoginResponse(existingUser.getId(), existingUser.getUsername(), existingUser.getRemainingVotes());
    }
}