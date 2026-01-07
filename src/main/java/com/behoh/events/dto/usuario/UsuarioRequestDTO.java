package com.behoh.events.dto.usuario;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequestDTO(@NotBlank String nome) {}
