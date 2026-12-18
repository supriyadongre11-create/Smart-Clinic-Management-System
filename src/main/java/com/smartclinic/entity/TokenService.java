
package com.smartclinic.service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class TokenService {

    private static final long TOKEN_EXPIRATION_SECONDS = 3600;

    private final SecureRandom secureRandom = new SecureRandom();

    private final Map<String, TokenDetails> tokens =
            new ConcurrentHashMap<>();

    // Generate a secure authentication token
    public String generateToken(
            String email, String role, Long userId) {

        byte[] randomBytes = new byte[32];
        secureRandom.nextBytes(randomBytes);

        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(randomBytes);

        Instant expiryTime = Instant.now()
                .plusSeconds(TOKEN_EXPIRATION_SECONDS);

        tokens.put(token,
                new TokenDetails(email, role, userId, expiryTime));

        return token;
    }

    // Validate authentication token
    public boolean validateToken(String token) {

        if (token == null || token.isBlank()) {
            return false;
        }

        TokenDetails details = tokens.get(token);

        if (details == null) {
            return false;
        }

        if (Instant.now().isAfter(details.getExpiryTime())) {
            tokens.remove(token);
            return false;
        }

        return true;
    }

    // Retrieve email associated with token
    public String getEmailFromToken(String token) {

        TokenDetails details = tokens.get(token);

        if (!validateToken(token)) {
            return null;
        }

        return details.getEmail();
    }

    // Retrieve role associated with token
    public String getRoleFromToken(String token) {

        if (!validateToken(token)) {
            return null;
        }

        return tokens.get(token).getRole();
    }

    // Retrieve user ID associated with token
    public Long getUserIdFromToken(String token) {

        if (!validateToken(token)) {
            return null;
        }

        return tokens.get(token).getUserId();
    }

    // Invalidate token during logout
    public void invalidateToken(String token) {
        if (token != null) {
            tokens.remove(token);
        }
    }

    // Token information
    private static class TokenDetails {

        private final String email;
        private final String role;
        private final Long userId;
        private final Instant expiryTime;

        public TokenDetails(
                String email,
                String role,
                Long userId,
                Instant expiryTime) {

            this.email = email;
            this.role = role;
            this.userId = userId;
            this.expiryTime = expiryTime;
        }

        public String getEmail() {
            return email;
        }

        public String getRole() {
            return role;
        }

        public Long getUserId() {
            return userId;
        }

        public Instant getExpiryTime() {
            return expiryTime;
        }
    }
}
