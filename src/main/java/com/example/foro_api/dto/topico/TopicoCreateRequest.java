package com.example.foro_api.dto.topico;

import jakarta.validation.constraints.NotBlank;

public record TopicoCreateRequest(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        String curso
) {}
