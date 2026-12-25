package com.tomato.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {



    private final String secret =
        "TomatoLiveSecretKeyForJwtToken2026SecureKey";

    private SecretKey getKey() {

        return Keys.hmacShaKeyFor(
            secret.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateToken(String username) {

        return Jwts.builder()
            .subject(username)
            .issuedAt(new Date())
            .expiration(
                new Date(System.currentTimeMillis()
                    + 86400000)
            )
            .signWith(getKey())
            .compact();
    }

    public String extractUsername(String token) {

        return Jwts.parser()
            .verifyWith(getKey())
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
    }

	public boolean validateToken(String token) {
		// TODO Auto-generated method stub
		return false;
	}
}



