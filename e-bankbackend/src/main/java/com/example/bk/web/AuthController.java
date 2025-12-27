package com.example.bk.web;

import com.example.bk.dtos.LoginRequest;
import com.example.bk.dtos.LoginResponse;
import com.example.bk.entities.User;
import com.example.bk.repositories.UserRepository;
import com.example.bk.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Email ou mot de passe incorrect");
        }

        Long clientId = user.getClient() != null ? user.getClient().getId() : null;

        String token = jwtUtil.generateToken(
                user.getEmail(),
                new ArrayList<>(user.getRoles()),
                clientId
        );

        return ResponseEntity.ok(new LoginResponse(
                token,
                user.getEmail(),
                user.getNom(),
                new ArrayList<>(user.getRoles()),
                clientId
        ));
    }
}