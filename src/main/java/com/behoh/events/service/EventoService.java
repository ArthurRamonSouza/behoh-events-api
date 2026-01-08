package com.behoh.events.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.behoh.events.dto.evento.EventoRequestDTO;
import com.behoh.events.dto.evento.EventoResponseDTO;
import com.behoh.events.dto.evento.EventoUpdateDTO;
import com.behoh.events.exception.ResourceNotFoundException;
import com.behoh.events.mapper.EventoMapper;
import com.behoh.events.model.Evento;
import com.behoh.events.repository.EventoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EventoService {

    private final EventoRepository eventoRepository;
    private final EventoMapper eventoMapper;

    @Transactional
    public EventoResponseDTO criar(EventoRequestDTO eventoRequest) {
        Evento evento = eventoMapper.requestDtoToEntity(eventoRequest);
        evento = eventoRepository.save(evento);
        return eventoMapper.entityToResponseDto(evento);
    }

    public Evento buscarEntidadePorId(Long id) {
        return eventoRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Evento", "ID", id));
    }

    @Transactional(readOnly = true)
    public EventoResponseDTO buscarPorId(Long id) {
        return eventoMapper.entityToResponseDto(this.buscarEntidadePorId(id));
    }

    @Transactional(readOnly = true)
    public Page<EventoResponseDTO> buscarTodos(Pageable pageable) {
        return eventoRepository.findAll(pageable).map(eventoMapper::entityToResponseDto);
    }

    @Transactional
    public EventoResponseDTO atualizar(Long id, EventoUpdateDTO eventoUpdate) {
        Evento eventoExistente = this.buscarEntidadePorId(id);
        eventoMapper.updateEntityFromUpdateDto(eventoUpdate, eventoExistente);
        return eventoMapper.entityToResponseDto(eventoExistente);
    }

    @Transactional
    public void deletar(Long id) {
        eventoRepository.delete(this.buscarEntidadePorId(id));
    }

}
