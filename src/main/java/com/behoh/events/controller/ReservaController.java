package com.behoh.events.controller;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.behoh.events.dto.reserva.ReservaRequestDTO;
import com.behoh.events.dto.reserva.ReservaResponseDTO;
import com.behoh.events.dto.reserva.ReservaUpdateDTO;
import com.behoh.events.service.ReservaService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;

@RestController
@Validated
@AllArgsConstructor
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

     @PostMapping
    public ResponseEntity<ReservaResponseDTO> criar(@RequestBody @Valid ReservaRequestDTO reservaRequest) {
        ReservaResponseDTO novaReserva = reservaService.criar(reservaRequest);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
        .queryParam("usuarioId", novaReserva.usuarioId())
        .queryParam("eventoId", novaReserva.eventoId())
        .build()
        .toUri();

        return ResponseEntity.created(uri).body(novaReserva);
    }

    @DeleteMapping("/usuario/{usuarioId}/evento/{eventoId}")
    public ResponseEntity<Void> cancelar(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId) {
        reservaService.cancelarReserva(usuarioId, eventoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Page<ReservaResponseDTO>> buscarPorUsuario(
        @PathVariable @Positive Long usuarioId, 
        @PageableDefault(size = 10, sort = "dataReserva") Pageable pageable) {
        Page<ReservaResponseDTO> reservas = reservaService.buscarPorUsuarioId(usuarioId, pageable);
        return ResponseEntity.ok(reservas);
    }

    @GetMapping("/evento/{eventoId}")
    public ResponseEntity<Page<ReservaResponseDTO>> buscarPorEvento(
        @PathVariable @Positive Long eventoId,
        @PageableDefault(size = 10, sort = "dataReserva") Pageable pageable) {
        Page<ReservaResponseDTO> reservas = reservaService.buscarPorEventoId(eventoId, pageable);
        return ResponseEntity.ok(reservas);
    }

    @PutMapping("/usuario/{usuarioId}/evento/{eventoId}")
    public ResponseEntity<ReservaResponseDTO> atualizar(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId, @RequestBody @Valid ReservaUpdateDTO reservaUpdate) {
        ReservaResponseDTO reservaAtualizada = reservaService.atualizar(usuarioId, eventoId, reservaUpdate);
        return ResponseEntity.ok(reservaAtualizada);
    }

    @DeleteMapping("/usuario/{usuarioId}/evento/{eventoId}/cancelar")
    public ResponseEntity<Void> deletar(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId) {
        reservaService.deletar(usuarioId, eventoId);
        return ResponseEntity.noContent().build();
    }
}
