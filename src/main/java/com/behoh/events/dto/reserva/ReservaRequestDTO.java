package com.behoh.events.dto.reserva;

import java.time.LocalDateTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ReservaRequestDTO(
    @NotNull @Positive Long usuarioId,
    @NotNull @Positive Long eventoId,
    @NotNull @FutureOrPresent LocalDateTime dataExpiracao
) {}
