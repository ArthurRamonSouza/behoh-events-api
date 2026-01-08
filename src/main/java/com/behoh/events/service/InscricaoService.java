package com.behoh.events.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.behoh.events.dto.inscricao.InscricaoRequestDTO;
import com.behoh.events.dto.inscricao.InscricaoResponseDTO;
import com.behoh.events.dto.inscricao.InscricaoUpdateDTO;
import com.behoh.events.exception.ResourceNotFoundException;
import com.behoh.events.mapper.InscricaoMapper;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Inscricao;
import com.behoh.events.model.InscricaoStatus;
import com.behoh.events.model.Reserva;
import com.behoh.events.model.ReservaStatus;
import com.behoh.events.model.Usuario;
import com.behoh.events.repository.InscricaoRepository;
import com.behoh.events.validator.cancelamento.CancelarInscricaoValidator;
import com.behoh.events.validator.conversao.ConversaoReservaInscricaoValidator;
import com.behoh.events.validator.entrada.EntradaEventoValidator;
import com.behoh.events.validator.inscricao.CriacaoValidator;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class InscricaoService {

    private final InscricaoRepository inscricaoRepository;
    private final UsuarioService usuarioService;
    private final EventoService eventoService;
    private final ReservaService reservaService;
    private final InscricaoMapper inscricaoMapper;
    private final List<CriacaoValidator> criacaoValidators;
    private final List<EntradaEventoValidator> entradaEventoValidators;
    private final List<CancelarInscricaoValidator> cancelarInscricaoValidators;
    private final List<ConversaoReservaInscricaoValidator> conversaoReservaInscricaoValidators;

    @Transactional
    public InscricaoResponseDTO criar(InscricaoRequestDTO inscricaoRequest) {
        Usuario usuario = usuarioService.buscarEntidadePorId(inscricaoRequest.usuarioId());
    
        Evento evento = eventoService.buscarEntidadePorId(inscricaoRequest.eventoId());
        
        criacaoValidators.forEach(validator -> validator.validar(usuario, evento));
        
        Inscricao inscricao = Inscricao.builder()
        .usuario(usuario)
        .evento(evento)
        .entradaRealizada(false)
        .build();

        inscricaoRepository.save(inscricao);

        return inscricaoMapper.entityToResponseDto(inscricao);
    }

    private Inscricao buscarEntidadePorUsuarioIdEEventoId(Long usuarioId, Long eventoId) {
        return inscricaoRepository.findByUsuarioIdAndEventoId(usuarioId, eventoId)
        .orElseThrow(() -> new ResourceNotFoundException("Inscricao", "IDs", String.format("Usuario %d e Evento %d", usuarioId, eventoId)));
    }

    @Transactional
    public InscricaoResponseDTO registrarEntrada(Long usuarioId, Long eventoId) {
        Inscricao inscricao = this.buscarEntidadePorUsuarioIdEEventoId(usuarioId, eventoId);
        entradaEventoValidators.forEach(validator -> validator.validar(inscricao));
        inscricao.setEntradaRealizada(true);
        inscricao.setStatus(InscricaoStatus.REALIZADA);
        return inscricaoMapper.entityToResponseDto(inscricao);
    }

    @Transactional
    public void cancelarInscricao(Long usuarioId, Long eventoId) {
        Inscricao inscricao = this.buscarEntidadePorUsuarioIdEEventoId(usuarioId, eventoId);
        cancelarInscricaoValidators.forEach(validator -> validator.validar(inscricao));
        inscricao.setStatus(InscricaoStatus.CANCELADA);
    }

    @Transactional
    public Long qtdInscritosPorEvento(Long eventoId) {
        return inscricaoRepository.countByEventoId(eventoId);
    }

    @Transactional
    public InscricaoResponseDTO converterReservaParaInscricao(Long usuarioId, Long eventoId) {
        Reserva reserva = reservaService.buscarEntidadePorUsuarioIdEEventoId(usuarioId, eventoId);

        conversaoReservaInscricaoValidators.forEach(validator -> validator.validar(reserva));
        
        Inscricao inscricao = Inscricao.builder()
        .usuario(reserva.getUsuario())
        .evento(reserva.getEvento())
        .entradaRealizada(false)
        .build();

        reserva.setStatus(ReservaStatus.CONVERTIDA);

        inscricaoRepository.save(inscricao);

        return inscricaoMapper.entityToResponseDto(inscricao);
    }

    @Transactional(readOnly = true)
    public Page<InscricaoResponseDTO> buscarPorUsuarioId(Long id, Pageable pageable) {
        Page<Inscricao> inscricoes = inscricaoRepository.findByUsuarioId(id, pageable);
        return inscricoes.map(inscricaoMapper::entityToResponseDto);
    }

    @Transactional(readOnly = true)
    public Page<InscricaoResponseDTO> buscarPorEventoId(Long id, Pageable pageable) {
        Page<Inscricao> inscricoes = inscricaoRepository.findByEventoId(id, pageable);
        return inscricoes.map(inscricaoMapper::entityToResponseDto);
    }

    @Transactional
    public InscricaoResponseDTO atualizar(Long usuarioId, Long eventoId, InscricaoUpdateDTO inscricaoUpdate) {
        Inscricao inscricaoExistente = this.buscarEntidadePorUsuarioIdEEventoId(usuarioId, eventoId);
        inscricaoMapper.updateEntityFromUpdateDto(inscricaoUpdate, inscricaoExistente);
        return inscricaoMapper.entityToResponseDto(inscricaoExistente);
    }

    @Transactional
    public void deletar(Long usuarioId, Long eventoId) {
        inscricaoRepository.delete(this.buscarEntidadePorUsuarioIdEEventoId(usuarioId, eventoId));
    }

}
