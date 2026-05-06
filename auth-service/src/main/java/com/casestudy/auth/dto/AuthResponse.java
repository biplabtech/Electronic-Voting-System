package com.casestudy.auth.dto;

public class AuthResponse {

    private final String token;
    private final String username;
    private final String role;

    public AuthResponse(final String token, final String username, final String role) {
        this.token = token;
        this.username = username;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}
