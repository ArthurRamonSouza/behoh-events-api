package com.behoh.events.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.behoh.events.dto.EventoRequestDTO;
import com.behoh.events.dto.EventoResponseDTO;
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
        Evento evento = eventoMapper.toEvento(eventoRequest);
        evento = eventoRepository.save(evento);
        return eventoMapper.toResponseDTO(evento);
    }

}
