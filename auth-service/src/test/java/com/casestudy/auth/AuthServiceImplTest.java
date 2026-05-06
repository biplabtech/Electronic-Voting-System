package com.casestudy.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.casestudy.auth.dto.AuthRequest;
import com.casestudy.auth.dto.AuthResponse;
import com.casestudy.auth.dto.RegisterRequest;
import com.casestudy.auth.entity.AppUser;
import com.casestudy.auth.repository.AppUserRepository;
import com.casestudy.auth.service.impl.AuthServiceImpl;
import com.casestudy.common.exception.BusinessException;
import com.casestudy.common.security.JwtService;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private AppUserRepository appUserRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthServiceImpl authService;

    @Test
    void shouldRegisterUser() {
        final RegisterRequest request = new RegisterRequest();
        request.setUsername("user1");
        request.setPassword("Password@1");
        request.setRole("USER");

        when(appUserRepository.existsByUsername("user1")).thenReturn(false);
        when(passwordEncoder.encode("Password@1")).thenReturn("encoded");
        when(jwtService.generateToken(any(), any())).thenReturn("token");

        final AuthResponse response = authService.register(request);

        assertEquals("token", response.getToken());
        assertEquals("USER", response.getRole());
        verify(appUserRepository).save(any(AppUser.class));
    }

    @Test
    void shouldThrowWhenUsernameAlreadyExists() {
        final RegisterRequest request = new RegisterRequest();
        request.setUsername("user1");
        request.setPassword("Password@1");
        request.setRole("USER");

        when(appUserRepository.existsByUsername("user1")).thenReturn(true);

        assertThrows(BusinessException.class, () -> authService.register(request));
    }

    @Test
    void shouldLoginUser() {
        final AuthRequest request = new AuthRequest();
        request.setUsername("admin");
        request.setPassword("Admin@123");

        final AppUser user = new AppUser();
        user.setUsername("admin");
        user.setRole("ADMIN");

        when(appUserRepository.findByUsername("admin")).thenReturn(Optional.of(user));
        when(jwtService.generateToken(any(), any())).thenReturn("jwt-token");

        final AuthResponse response = authService.login(request);

        assertEquals("jwt-token", response.getToken());
        assertEquals("ADMIN", response.getRole());
    }
}
