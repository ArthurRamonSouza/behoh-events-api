package com.behoh.events.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.behoh.events.dto.EventoRequestDTO;
import com.behoh.events.dto.EventoResponseDTO;
import com.behoh.events.service.EventoService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/eventos")
public class EventoController {

    private final EventoService eventoService;

    @PostMapping
    public ResponseEntity<EventoResponseDTO> criar(@RequestBody @Valid EventoRequestDTO eventoRequest) {
        EventoResponseDTO novoEvento = eventoService.criar(eventoRequest);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(novoEvento.id())
        .toUri();

        return ResponseEntity.created(uri).body(novoEvento);
    }

}
