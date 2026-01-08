package com.behoh.events.dto.reserva;

import java.time.LocalDateTime;

import com.behoh.events.model.ReservaStatus;

public record ReservaResponseDTO(
    Long usuarioId, 
    Long eventoId, 
    LocalDateTime dataReserva,
    LocalDateTime dataExpiracao,
    ReservaStatus status
) {}
