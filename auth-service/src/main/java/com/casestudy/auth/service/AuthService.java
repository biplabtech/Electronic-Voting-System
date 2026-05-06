package com.casestudy.auth.service;

import com.casestudy.auth.dto.AuthRequest;
import com.casestudy.auth.dto.AuthResponse;
import com.casestudy.auth.dto.RegisterRequest;

public interface AuthService {

    AuthResponse login(AuthRequest request);

    AuthResponse register(RegisterRequest request);
}
