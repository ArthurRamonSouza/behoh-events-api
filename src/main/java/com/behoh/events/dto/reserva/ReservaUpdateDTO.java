package com.behoh.events.dto.reserva;

import java.time.LocalDateTime;

import com.behoh.events.model.ReservaStatus;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public record ReservaUpdateDTO(
    @NotNull @PastOrPresent LocalDateTime dataReserva,
    @NotNull @FutureOrPresent LocalDateTime dataExpiracao,
    @NotNull ReservaStatus status
) {}
