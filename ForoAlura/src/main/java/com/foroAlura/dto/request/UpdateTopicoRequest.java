package com.foroAlura.dto.request;

import com.foroAlura.model.EstadoTopico;

public record UpdateTopicoRequest(
        String titulo,
        String mensaje,
        String curso,
        EstadoTopico estado
) {}
