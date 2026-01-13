package com.example.event_notificator.service.auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Service
public class JwtTokenService {

    private final SecretKeySpec signKey;

    private static final Logger log = LoggerFactory.getLogger(JwtTokenService.class);

    public JwtTokenService(
            @Value("${jwt.secret-key}") String signKey) {
        this.signKey = new SecretKeySpec(
                signKey.getBytes(StandardCharsets.UTF_8),
                SignatureAlgorithm.HS256.getJcaName());
    }

    public boolean isTokenValid(String jwtToken) {
        try {
            Jwts.parser()
                    .setSigningKey(signKey)
                    .build()
                    .parse(jwtToken);
            return true;
        } catch (Exception e) {
            log.info("Invalid JWT: {}", e.getMessage());
            return false;
        }
    }

    public String getLoginFromToken(String jwtToken) {
        return Jwts.parser()
                .setSigningKey(signKey)
                .build()
                .parseClaimsJws(jwtToken)
                .getPayload()
                .getSubject();
    }

    public String getRoleFromToken(String jwtToken) {
        var role = Jwts.parser()
                .setSigningKey(signKey)
                .build()
                .parseClaimsJws(jwtToken)
                .getBody()
                .get("role", String.class);
        return role;
    }

    public Long getUserIdFromToken(String jwtToken) {
        return Jwts.parser()
                .setSigningKey(signKey)
                .build()
                .parseClaimsJws(jwtToken)
                .getBody()
                .get("id", Long.class);
    }
}
