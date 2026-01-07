package com.behoh.events.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.behoh.events.dto.InscricaoRequestDTO;
import com.behoh.events.dto.InscricaoResponseDTO;
import com.behoh.events.exception.ResourceNotFoundException;
import com.behoh.events.mapper.InscricaoMapper;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Inscricao;
import com.behoh.events.model.Usuario;
import com.behoh.events.repository.EventoRepository;
import com.behoh.events.repository.InscricaoRepository;
import com.behoh.events.repository.UsuarioRepository;
import com.behoh.events.validator.cancelamento.CancelarInscricaoValidator;
import com.behoh.events.validator.entrada.EntradaEventoValidator;
import com.behoh.events.validator.inscricao.CriacaoValidator;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class InscricaoService {

    private final InscricaoRepository inscricaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EventoRepository eventoRepository;
    private final InscricaoMapper inscricaoMapper;
    private final List<CriacaoValidator> criacaoValidators;
    private final List<EntradaEventoValidator> entradaEventoValidators;
    private final List<CancelarInscricaoValidator> cancelarInscricaoValidators;

    @Transactional
    public InscricaoResponseDTO criar(InscricaoRequestDTO inscricaoRequest) {
        Usuario usuario = usuarioRepository.findById(inscricaoRequest.usuarioId())
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", "ID", inscricaoRequest.usuarioId()));
    
        Evento evento = eventoRepository.findById(inscricaoRequest.eventoId())
        .orElseThrow(() -> new ResourceNotFoundException("Evento", "ID", inscricaoRequest.eventoId()));
        
        criacaoValidators.forEach(validator -> validator.validar(usuario, evento));
        
        Inscricao inscricao = Inscricao.builder()
            .usuario(usuario)
            .evento(evento)
            .dataInscricao(LocalDateTime.now())
            .entradaRealizada(false)
            .build();

        inscricaoRepository.save(inscricao);

        return inscricaoMapper.toResponseDTO(inscricao);
    }

    @Transactional
    public InscricaoResponseDTO registrarEntrada(Long usuarioId, Long eventoId) {
        Inscricao inscricao = inscricaoRepository.findByUsuarioIdAndEventoId(usuarioId, eventoId)
        .orElseThrow(() -> new ResourceNotFoundException("Inscricao", "IDs", String.format("Usuario %d e Evento %d", usuarioId, eventoId)));
        
        entradaEventoValidators.forEach(validator -> validator.validar(inscricao));

        inscricao.setEntradaRealizada(true);
        Inscricao inscricaoAtualizada = inscricaoRepository.save(inscricao);
        return inscricaoMapper.toResponseDTO(inscricaoAtualizada);
    }

    @Transactional
    public void cancelarInscricao(Long usuarioId, Long eventoId) {
        Inscricao inscricao = inscricaoRepository.findByUsuarioIdAndEventoId(usuarioId, eventoId)
        .orElseThrow(() -> new ResourceNotFoundException("Inscricao", "IDs", String.format("Usuario %d e Evento %d", usuarioId, eventoId)));

        cancelarInscricaoValidators.forEach(validator -> validator.validar(inscricao));

        inscricaoRepository.delete(inscricao);
    }

    @Transactional(readOnly = true)
    public Page<InscricaoResponseDTO> buscarPorUsuarioId(Long id, Pageable pageable) {
        Page<Inscricao> inscricoes = inscricaoRepository.findByUsuarioId(id, pageable);
        return inscricoes.map(inscricaoMapper::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public Page<InscricaoResponseDTO> buscarPorEventoId(Long id, Pageable pageable) {
        Page<Inscricao> inscricoes = inscricaoRepository.findByEventoId(id, pageable);
        return inscricoes.map(inscricaoMapper::toResponseDTO);
    }

}
