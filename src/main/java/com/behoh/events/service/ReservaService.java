package com.behoh.events.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.behoh.events.dto.reserva.ReservaRequestDTO;
import com.behoh.events.dto.reserva.ReservaResponseDTO;
import com.behoh.events.dto.reserva.ReservaUpdateDTO;
import com.behoh.events.exception.ResourceNotFoundException;
import com.behoh.events.mapper.ReservaMapper;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Reserva;
import com.behoh.events.model.ReservaStatus;
import com.behoh.events.model.Usuario;
import com.behoh.events.repository.ReservaRepository;
import com.behoh.events.validator.cancelamento.CancelarReservaValidator;
import com.behoh.events.validator.inscricao.CriacaoValidator;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final UsuarioService usuarioService;
    private final EventoService eventoService;
    private final ReservaMapper reservaMapper;
    private final List<CriacaoValidator> criacaoValidators;
    private final List<CancelarReservaValidator> cancelarReservaValidators;
    
    @Transactional
    public ReservaResponseDTO criar(ReservaRequestDTO reservaRequest) {
        Usuario usuario = usuarioService.buscarEntidadePorId(reservaRequest.usuarioId());
        Evento evento = eventoService.buscarEntidadePorId(reservaRequest.eventoId());

        criacaoValidators.forEach(validator -> validator.validar(usuario, evento));
        
        Reserva reserva = Reserva.builder()
        .usuario(usuario)
        .evento(evento)
        .dataExpiracao(reservaRequest.dataExpiracao())
        .build();

        reservaRepository.save(reserva);

        return reservaMapper.entityToResponseDto(reserva);
    }

    public Reserva buscarEntidadePorUsuarioIdEEventoId(Long usuarioId, Long eventoId) {
        return reservaRepository.findByUsuarioIdAndEventoId(usuarioId, eventoId)
        .orElseThrow(() -> new ResourceNotFoundException("Reserva", "IDs", String.format("Usuario %d e Evento %d", usuarioId, eventoId)));
    }

    @Transactional
    public void cancelarReserva(Long usuarioId, Long eventoId) {
        Reserva reserva = this.buscarEntidadePorUsuarioIdEEventoId(usuarioId, eventoId);
        cancelarReservaValidators.forEach(validator -> validator.validar(reserva));
        reserva.setStatus(ReservaStatus.CANCELADA);
    }

    @Transactional
    public Long qtdReservasPorEvento(Long eventoId) {
        return reservaRepository.countByEventoId(eventoId);
    }

    @Transactional(readOnly = true)
    public Page<ReservaResponseDTO> buscarPorUsuarioId(Long id, Pageable pageable) {
        Page<Reserva> reservas = reservaRepository.findByUsuarioId(id, pageable);
        return reservas.map(reservaMapper::entityToResponseDto);
    }

    @Transactional(readOnly = true)
    public Page<ReservaResponseDTO> buscarPorEventoId(Long id, Pageable pageable) {
        Page<Reserva> reservas = reservaRepository.findByEventoId(id, pageable);
        return reservas.map(reservaMapper::entityToResponseDto);
    }

    @Transactional
    public ReservaResponseDTO atualizar(Long usuarioId, Long eventoId, ReservaUpdateDTO reservaUpdate) {
        Reserva inscricaoExistente = this.buscarEntidadePorUsuarioIdEEventoId(usuarioId, eventoId);
        reservaMapper.updateEntityFromUpdateDto(reservaUpdate, inscricaoExistente);
        return reservaMapper.entityToResponseDto(inscricaoExistente);
    }

    @Transactional
    public void deletar(Long usuarioId, Long eventoId) {
        reservaRepository.delete(this.buscarEntidadePorUsuarioIdEEventoId(usuarioId, eventoId));
    }    

}
