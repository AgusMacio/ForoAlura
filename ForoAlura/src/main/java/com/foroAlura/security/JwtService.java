package com.foroAlura.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.foroAlura.model.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class JwtService {

	private static final String ISSUER = "ForoAlura";

	@Value("${api.security.secret}")
	private String secret;

	@Value("${api.security.expiration}")
	private long expirationMs;

	public String generateToken(Usuario usuario) {
		return JWT.create()
				.withIssuer(ISSUER)
				.withSubject(usuario.getEmail())
				.withClaim("id", usuario.getId())
				.withExpiresAt(Instant.now().plus(expirationMs, ChronoUnit.MILLIS))
				.sign(algorithm());
	}

	public String extractEmail(String token) {
		return JWT.require(algorithm())
				.withIssuer(ISSUER)
				.build()
				.verify(token)
				.getSubject();
	}

	public boolean isValid(String token) {
		try {
			JWT.require(algorithm()).withIssuer(ISSUER).build().verify(token);
			return true;
		} catch (JWTVerificationException e) {
			return false;
		}
	}

	private Algorithm algorithm() {
		return Algorithm.HMAC256(secret);
	}

}
