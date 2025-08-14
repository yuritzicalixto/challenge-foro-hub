package com.example.foro_api.dto.topico;

import java.time.Instant;

public record TopicoResponse(
        Long id,
        String titulo,
        String mensaje,
        String curso,
        Instant creadoEn,
        Long autorId,
        String autorNombre
) {}
