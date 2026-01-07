package com.behoh.events.dto.evento;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EventoRequestDTO(
    @NotBlank String nome,
    @NotNull @Positive int vagas,
    @NotNull @Future LocalDateTime dataInicio,
    @NotNull @Future LocalDateTime dataFim
) {}
