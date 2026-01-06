package com.behoh.events.dto;

import java.time.LocalDateTime;

public record InscricaoResponseDTO(Long usuarioId, Long eventoId, boolean entradaRealizada, LocalDateTime dataInscricao) {}
