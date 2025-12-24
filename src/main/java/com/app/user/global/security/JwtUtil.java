package com.app.user.global.security;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    private final RSAKeyProvider rsaKeyProvider;
    public JwtUtil(RSAKeyProvider rsaKeyProvider) {
        this.rsaKeyProvider = rsaKeyProvider;
    }

    public Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(rsaKeyProvider.getPublicKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public static JwtUser currentUser() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        return (JwtUser) auth.getPrincipal();
    }

}
