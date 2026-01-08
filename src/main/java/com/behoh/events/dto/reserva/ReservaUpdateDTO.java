package com.behoh.events.dto.reserva;

import java.time.LocalDateTime;

import com.behoh.events.model.ReservaStatus;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.PastOrPresent;

public record ReservaUpdateDTO(
    @PastOrPresent LocalDateTime dataReserva,
    @FutureOrPresent LocalDateTime dataExpiracao,
    ReservaStatus status
) {}
