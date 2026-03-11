package com.foroAlura.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CreateTopicoRequest(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotBlank String curso
) {}
