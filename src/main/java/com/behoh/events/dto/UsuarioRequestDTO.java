package com.behoh.events.dto;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequestDTO(@NotBlank String nome) {}
