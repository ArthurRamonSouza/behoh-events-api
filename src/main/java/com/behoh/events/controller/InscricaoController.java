package com.behoh.events.controller;

import java.net.URI;
import java.util.List;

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

import com.behoh.events.dto.InscricaoRequestDTO;
import com.behoh.events.dto.InscricaoResponseDTO;
import com.behoh.events.service.InscricaoService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;

@RestController
@Validated
@AllArgsConstructor
@RequestMapping("/inscricoes")
public class InscricaoController {

    private final InscricaoService inscricaoService;

    @PostMapping
    public ResponseEntity<InscricaoResponseDTO> criar(@RequestBody @Valid InscricaoRequestDTO inscricaoRequest) {
        InscricaoResponseDTO novaInscricao = inscricaoService.criar(inscricaoRequest);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
        .queryParam("usuarioId", novaInscricao.usuarioId())
        .queryParam("eventoId", novaInscricao.eventoId())
        .build()
        .toUri();

        return ResponseEntity.created(uri).body(novaInscricao);
    }

    @DeleteMapping("/usuario/{usuarioId}/evento/{eventoId}")
    public ResponseEntity<Void> cancelar(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId) {
        inscricaoService.cancelarInscricao(usuarioId, eventoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<InscricaoResponseDTO>> inscricoesUsuario(@PathVariable @Positive Long usuarioId) {
        List<InscricaoResponseDTO> inscricoes = inscricaoService.buscarPorUsuarioId(usuarioId);
        return ResponseEntity.ok(inscricoes);
    }

    @GetMapping("/evento/{eventoId}")
    public ResponseEntity<List<InscricaoResponseDTO>> inscricoesEvento(@PathVariable @Positive Long eventoId) {
        List<InscricaoResponseDTO> inscricoes = inscricaoService.buscarPorEventoId(eventoId);
        return ResponseEntity.ok(inscricoes);
    }

   @PutMapping("/usuario/{usuarioId}/evento/{eventoId}/check-in")
    public ResponseEntity<InscricaoResponseDTO> registrarEntrada(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId) {
        InscricaoResponseDTO entradaRegistrada = inscricaoService.registrarEntrada(usuarioId, eventoId);
        return ResponseEntity.ok(entradaRegistrada);
    }

}
