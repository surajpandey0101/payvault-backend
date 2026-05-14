package com.payvault.jwtAuth;

import java.util.Date;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.payvault.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {

	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.access-expiry}")
	private long accessExpiry;

	@Value("${jwt.refresh-expiry}")
	private long refreshExpiry;

	// ================= GENERATE ACCESS TOKEN =================

	public String generateAccessToken(User user) {

		return Jwts.builder()

				.subject(user.getEmailId())

				.claim("role", user.getRole().name())

				.claim("userId", user.getId().toString())

				.issuedAt(new Date())

				.expiration(new Date(System.currentTimeMillis() + accessExpiry))

				.signWith(getKey())

				.compact();
	}

	// ================= GENERATE REFRESH TOKEN =================

	public String generateRefreshToken() {

		return UUID.randomUUID().toString() + UUID.randomUUID().toString();
	}

	// ================= EXTRACT EMAIL =================

	public String extractEmail(String token) {

		return getClaims(token).getSubject();
	}

	// ================= EXTRACT ROLE =================

	public String extractRole(String token) {

		return getClaims(token).get("role", String.class);
	}

	// ================= EXTRACT USER ID =================

	public String extractUserId(String token) {

		return getClaims(token).get("userId", String.class);
	}

	// ================= VALIDATE TOKEN =================

	public boolean isTokenValid(String token) {

		try {

			Claims claims = getClaims(token);

			return !claims.getExpiration().before(new Date());

		} catch (JwtException | IllegalArgumentException e) {

			return false;
		}
	}

	// ================= GET CLAIMS =================

	private Claims getClaims(String token) {

		return Jwts.parser()

				.verifyWith(getKey())

				.build()

				.parseSignedClaims(token)

				.getPayload();
	}

	// ================= SECRET KEY =================

	private SecretKey getKey() {

		byte[] keyBytes = Decoders.BASE64.decode(secret);

		return Keys.hmacShaKeyFor(keyBytes);
	}

}