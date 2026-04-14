package com.auth.auth_app.dto.response;

public record AuthResponse(
        String token,
        String type,
        String username,
        String role
) {}