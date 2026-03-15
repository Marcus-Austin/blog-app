package com.austin.blog.controllers;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.austin.blog.domain.dto.AuthResponse;
import com.austin.blog.domain.dto.LoginRequest;
import com.austin.blog.service.AuthenticationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request){
        UserDetails userDetail = authenticationService.authenticate(
            request.getEmail(),
             request.getPassword());
        String tokenValue = authenticationService.generateToken(userDetail);
        AuthResponse authResponse = AuthResponse.builder()
                .token(tokenValue)
                .expiresIn(86400L) // 24 hour expiration
                .build();
                return ResponseEntity.ok(authResponse);
    }
}
