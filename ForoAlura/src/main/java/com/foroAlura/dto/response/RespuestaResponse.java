package com.foroAlura.dto.response;

import com.foroAlura.model.Respuesta;

import java.time.LocalDateTime;

public record RespuestaResponse(
        Long id,
        String mensaje,
        LocalDateTime fechaCreacion,
        AutorResponse autor
) {
	public RespuestaResponse(Respuesta r) {
		this(r.getId(), r.getMensaje(), r.getFechaCreacion(), new AutorResponse(r.getAutor()));
	}
}
