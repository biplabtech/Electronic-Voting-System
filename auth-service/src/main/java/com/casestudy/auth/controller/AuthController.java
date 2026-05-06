package com.casestudy.auth.controller;

import com.casestudy.auth.dto.AuthRequest;
import com.casestudy.auth.dto.AuthResponse;
import com.casestudy.auth.dto.RegisterRequest;
import com.casestudy.auth.service.AuthService;
import com.casestudy.common.api.ApiResponse;
import com.casestudy.common.api.ApiResponseBuilder;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;

    public AuthController(final AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody final RegisterRequest request) {
        LOGGER.info("Received register request for {}", request.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(HttpStatus.CREATED, "User registered successfully.",
                        authService.register(request)));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody final AuthRequest request) {
        LOGGER.info("Received login request for {}", request.getUsername());
        return ResponseEntity.ok(ApiResponseBuilder.success(HttpStatus.OK, "Login successful.",
                authService.login(request)));
    }
}
