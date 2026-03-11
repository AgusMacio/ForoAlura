package com.foroAlura.dto.response;

import com.foroAlura.model.EstadoTopico;
import com.foroAlura.model.Topico;

import java.time.LocalDateTime;
import java.util.List;

public record TopicoDetailResponse(
        Long id,
        String titulo,
        String mensaje,
        String curso,
        EstadoTopico estado,
        LocalDateTime fechaCreacion,
        AutorResponse autor,
        List<RespuestaResponse> respuestas
) {
	public TopicoDetailResponse(Topico t) {
		this(
			t.getId(),
			t.getTitulo(),
			t.getMensaje(),
			t.getCurso(),
			t.getEstado(),
			t.getFechaCreacion(),
			new AutorResponse(t.getAutor()),
			t.getRespuestas().stream().map(RespuestaResponse::new).toList()
		);
	}
}
