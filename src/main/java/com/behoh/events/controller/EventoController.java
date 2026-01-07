package com.behoh.events.controller;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.behoh.events.dto.evento.EventoRequestDTO;
import com.behoh.events.dto.evento.EventoResponseDTO;
import com.behoh.events.dto.evento.EventoUpdateDTO;
import com.behoh.events.service.EventoService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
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

    @GetMapping("/{id}")
    public ResponseEntity<EventoResponseDTO> buscarPorId(@PathVariable @Positive Long id) {
        EventoResponseDTO evento = eventoService.buscarPorId(id);
        return ResponseEntity.ok(evento);
    }

    @GetMapping
    public ResponseEntity<Page<EventoResponseDTO>> buscarTodos(@PageableDefault(size = 10, sort = "dataInicio") Pageable pageable) {
        Page<EventoResponseDTO> eventos = eventoService.buscarTodos(pageable);
        return ResponseEntity.ok(eventos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoResponseDTO> atualizar(@PathVariable @Positive Long id, @RequestBody @Valid EventoUpdateDTO eventoUpdate) {
        EventoResponseDTO eventoAtualizado = eventoService.atualizar(id, eventoUpdate);
        return ResponseEntity.ok(eventoAtualizado);
    }

    @DeleteMapping("/{id}/deletar")
    public ResponseEntity<Void> deletar(@PathVariable @Positive Long id) {
        eventoService.deletar(id);
        return ResponseEntity.noContent().build();
    }   

}
