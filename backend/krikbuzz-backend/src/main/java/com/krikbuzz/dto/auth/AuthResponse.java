package com.krikbuzz.dto.auth;

public record AuthResponse(

    String token,
    Long userId,
    String username,
    String email,
    String role

) {
}