package com.app.user.global.security;

public record JwtUser(
        String userId,
        String email,
        String type,
        Boolean isAdmin
) {
}
