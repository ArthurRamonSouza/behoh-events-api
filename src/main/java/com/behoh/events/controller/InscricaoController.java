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

import com.behoh.events.dto.inscricao.InscricaoRequestDTO;
import com.behoh.events.dto.inscricao.InscricaoResponseDTO;
import com.behoh.events.dto.inscricao.InscricaoUpdateDTO;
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
        .path("/usuario/{usuarioId}/evento/{eventoId}")
        .buildAndExpand(novaInscricao.usuarioId(), novaInscricao.eventoId())
        .toUri();

        return ResponseEntity.created(uri).body(novaInscricao);
    }

    @DeleteMapping("/usuario/{usuarioId}/evento/{eventoId}")
    public ResponseEntity<Void> cancelar(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId) {
        inscricaoService.cancelarInscricao(usuarioId, eventoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Page<InscricaoResponseDTO>> buscarPorUsuario(
        @PathVariable @Positive Long usuarioId, 
        @PageableDefault(size = 10, sort = "dataInscricao") Pageable pageable) {
        Page<InscricaoResponseDTO> inscricoes = inscricaoService.buscarPorUsuarioId(usuarioId, pageable);
        return ResponseEntity.ok(inscricoes);
    }

    @GetMapping("/evento/{eventoId}")
    public ResponseEntity<Page<InscricaoResponseDTO>> buscarPorEvento(
        @PathVariable @Positive Long eventoId,
        @PageableDefault(size = 10, sort = "dataInscricao") Pageable pageable) {
        Page<InscricaoResponseDTO> inscricoes = inscricaoService.buscarPorEventoId(eventoId, pageable);
        return ResponseEntity.ok(inscricoes);
    }

    @PutMapping("/usuario/{usuarioId}/evento/{eventoId}/check-in")
    public ResponseEntity<InscricaoResponseDTO> registrarEntrada(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId) {
        InscricaoResponseDTO entradaRegistrada = inscricaoService.registrarEntrada(usuarioId, eventoId);
        return ResponseEntity.ok(entradaRegistrada);
    }

    @PostMapping("/converter/{usuarioId}/evento/{eventoId}")
    public ResponseEntity<InscricaoResponseDTO> converterReserva(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId) {
        InscricaoResponseDTO novaInscricao = inscricaoService.converterReservaParaInscricao(usuarioId, eventoId);

        URI uri = ServletUriComponentsBuilder.fromCurrentServletMapping()
        .path("/inscricoes/usuario/{usuarioId}/evento/{eventoId}")
        .buildAndExpand(novaInscricao.usuarioId(), novaInscricao.eventoId())
        .toUri();

        return ResponseEntity.created(uri).body(novaInscricao);
    }

    @PutMapping("/usuario/{usuarioId}/evento/{eventoId}")
    public ResponseEntity<InscricaoResponseDTO> atualizar(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId, @RequestBody @Valid InscricaoUpdateDTO inscricaoUpdate) {
        InscricaoResponseDTO inscricaoAtualizada = inscricaoService.atualizar(usuarioId, eventoId, inscricaoUpdate);
        return ResponseEntity.ok(inscricaoAtualizada);
    }

    @DeleteMapping("/usuario/{usuarioId}/evento/{eventoId}/cancelar")
    public ResponseEntity<Void> deletar(@PathVariable @Positive Long usuarioId, @PathVariable @Positive Long eventoId) {
        inscricaoService.deletar(usuarioId, eventoId);
        return ResponseEntity.noContent().build();
    }

}
