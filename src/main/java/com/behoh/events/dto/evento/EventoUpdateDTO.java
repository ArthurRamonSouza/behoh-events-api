package com.behoh.events.dto.evento;

import java.time.LocalDateTime;

public record EventoUpdateDTO(
    String nome,
    int vagas,
    LocalDateTime dataInicio,
    LocalDateTime dataFim) {}
