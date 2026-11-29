package com.example.gateway;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Value("${security.jwt.secret}")
    private String secret;
    @Value("${security.demo.official.username}")
    private String officialUsername;
    @Value("${security.demo.official.password}")
    private String officialPassword;
    @Value("${security.demo.responder.username}")
    private String responderUsername;
    @Value("${security.demo.responder.password}")
    private String responderPassword;

    public record LoginRequest(String username, String password) { }
    public record LoginResponse(String accessToken, String tokenType, long expiresInSeconds, String role) { }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        String role;
        if (request != null && Objects.equals(officialUsername, request.username())
                && Objects.equals(officialPassword, request.password())) {
            role = "OFFICIAL";
        } else if (request != null && Objects.equals(responderUsername, request.username())
                && Objects.equals(responderPassword, request.password())) {
            role = "RESPONDER";
        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }
        Instant now = Instant.now();
        String token = Jwts.builder().subject(request.username()).claim("role", role)
                .issuedAt(Date.from(now)).expiration(Date.from(now.plusSeconds(3600)))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8))).compact();
        return new LoginResponse(token, "Bearer", 3600, role);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
