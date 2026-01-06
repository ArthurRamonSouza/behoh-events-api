package com.behoh.events.dto;

import java.time.LocalDateTime;

public record EventoResponseDTO(
    Long id,
    String nome,
    int vagas,
    LocalDateTime dataInicio,
    LocalDateTime dataFim
) {}
