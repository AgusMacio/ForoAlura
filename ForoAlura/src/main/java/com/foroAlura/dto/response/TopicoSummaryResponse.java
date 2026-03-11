package com.foroAlura.dto.response;

import com.foroAlura.model.EstadoTopico;
import com.foroAlura.model.Topico;

import java.time.LocalDateTime;

public record TopicoSummaryResponse(
        Long id,
        String titulo,
        String curso,
        EstadoTopico estado,
        LocalDateTime fechaCreacion,
        AutorResponse autor,
        int totalRespuestas
) {
	public TopicoSummaryResponse(Topico t) {
		this(
			t.getId(),
			t.getTitulo(),
			t.getCurso(),
			t.getEstado(),
			t.getFechaCreacion(),
			new AutorResponse(t.getAutor()),
			t.getRespuestas().size()
		);
	}
}
