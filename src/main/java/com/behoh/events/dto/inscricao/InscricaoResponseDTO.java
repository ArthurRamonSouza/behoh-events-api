package com.behoh.events.dto.inscricao;

import java.time.LocalDateTime;

import com.behoh.events.model.InscricaoStatus;

public record InscricaoResponseDTO(Long usuarioId, Long eventoId, boolean entradaRealizada, InscricaoStatus status, LocalDateTime dataInscricao) {}
