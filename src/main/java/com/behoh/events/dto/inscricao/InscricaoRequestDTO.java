package com.behoh.events.dto.inscricao;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record InscricaoRequestDTO(@NotNull @Positive Long usuarioId, @NotNull @Positive Long eventoId) {}
