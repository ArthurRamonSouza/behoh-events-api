package com.behoh.events.dto.inscricao;

import java.time.LocalDateTime;

import jakarta.validation.constraints.PastOrPresent;

public record InscricaoUpdateDTO(boolean entradaRealizada, @PastOrPresent LocalDateTime dataInscricao) {}
