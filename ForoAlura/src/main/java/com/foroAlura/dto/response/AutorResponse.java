package com.foroAlura.dto.response;

import com.foroAlura.model.Usuario;

public record AutorResponse(Long id, String nombre, String email) {
	public AutorResponse(Usuario u) {
		this(u.getId(), u.getNombre(), u.getEmail());
	}
}
