package com.behoh.events.dto.error;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Builder;

@Builder
public record ErrorResponse(
    String titulo,
    int status,
    LocalDateTime timestamp,
    String mensagem,
    List<CampoErro> campos
) {
    public record CampoErro(String nome, String mensagem) {}
}