package com.foroAlura.service;

import com.foroAlura.dto.request.LoginRequest;
import com.foroAlura.dto.response.TokenResponse;
import com.foroAlura.model.Usuario;
import com.foroAlura.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private JwtService jwtService;

	public TokenResponse login(LoginRequest request) {
		var auth = authManager.authenticate(
				new UsernamePasswordAuthenticationToken(request.email(), request.password())
		);
		String token = jwtService.generateToken((Usuario) auth.getPrincipal());
		return new TokenResponse(token);
	}

}
