package com.behoh.events.dto;

import java.time.LocalDateTime;

public record EventoResponseDTO(
    String nome,
    int vagas,
    LocalDateTime dataInicio,
    LocalDateTime dataFim
) {}
