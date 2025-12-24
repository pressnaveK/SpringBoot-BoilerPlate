package com.app.user.auth.service;
import com.app.user.global.security.RSAKeyProvider;
import com.app.user.global.security.UserType;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
    private final RSAKeyProvider rsaKeyProvider;
    private static final long ONE_HOUR = 1000 * 60*60;
    private static final long ONE_DAY = ONE_HOUR * 24;

    public AuthService(RSAKeyProvider rsaKeyProvider) {
        this.rsaKeyProvider = rsaKeyProvider;

    }
    public String generateToken(String userId, String email, UserType userType, Boolean isAdmin , long customExpiration) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("email", email);
        claims.put("type", userType.getType());
        claims.put("isAdmin", isAdmin);

        return Jwts.builder()
                .setSubject(userId)
                .setClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + customExpiration))
                .signWith(rsaKeyProvider.getPrivateKey(), SignatureAlgorithm.RS256)
                .compact();

    }
    public Map<String,String> generateTokens(String userId, String email, UserType userType, Boolean isAdmin ) {
        Map<String, String> tokens = new HashMap<>();
        tokens.put("access", generateToken(userId, email, userType, isAdmin, ONE_HOUR));
        tokens.put("refresh", generateToken(userId, email, userType, isAdmin, ONE_DAY));
        return tokens;
    }




}
