package com.example.milktea.service;

import com.example.milktea.dto.*;
import com.example.milktea.entity.User;
import com.example.milktea.repository.UserRepository;
import com.example.milktea.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    public String register(RegisterRequest request) {

        if (repository.existsByEmail(
                request.getEmail())) {

            throw new RuntimeException(
                    "Email already exists");
        }

        User user = User.builder()
                .phone(request.getPhone())
                .email(request.getEmail())
                .password(
                        encoder.encode(
                                request.getPassword()))
                .role("ROLE_USER")
                .build();

        repository.save(user);

        return "Register Success";
    }

    public AuthResponse login(
            LoginRequest request) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                ));

        String accessToken =
                jwtService.generateToken(
                        request.getEmail());

        String refreshToken =
                jwtService.generateToken(
                        request.getEmail());

        return new AuthResponse(
                accessToken,
                refreshToken
        );
    }
}