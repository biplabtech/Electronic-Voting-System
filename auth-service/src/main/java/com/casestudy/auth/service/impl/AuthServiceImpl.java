package com.casestudy.auth.service.impl;

import com.casestudy.auth.dto.AuthRequest;
import com.casestudy.auth.dto.AuthResponse;
import com.casestudy.auth.dto.RegisterRequest;
import com.casestudy.auth.entity.AppUser;
import com.casestudy.auth.repository.AppUserRepository;
import com.casestudy.auth.service.AuthService;
import com.casestudy.common.exception.BusinessException;
import com.casestudy.common.security.JwtService;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(final AppUserRepository appUserRepository,
                           final PasswordEncoder passwordEncoder,
                           final JwtService jwtService,
                           final AuthenticationManager authenticationManager) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public AuthResponse login(final AuthRequest request) {
        LOGGER.info("Authenticating user {}", request.getUsername());
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        final AppUser user = appUserRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException("User not found."));
        final String token = jwtService.generateToken(user.getUsername(), Map.of("role", user.getRole()));
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }

    @Override
    public AuthResponse register(final RegisterRequest request) {
        LOGGER.info("Registering user {}", request.getUsername());
        if (appUserRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException("Username already exists.");
        }

        final AppUser user = new AppUser();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        appUserRepository.save(user);

        final String token = jwtService.generateToken(user.getUsername(), Map.of("role", user.getRole()));
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }
}
