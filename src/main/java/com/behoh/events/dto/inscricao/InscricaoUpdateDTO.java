package com.behoh.events.dto.inscricao;

import java.time.LocalDateTime;

import com.behoh.events.model.InscricaoStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public record InscricaoUpdateDTO(boolean entradaRealizada, @NotNull InscricaoStatus status, @NotNull @PastOrPresent LocalDateTime dataInscricao) {}
