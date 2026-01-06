package com.behoh.events.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.behoh.events.dto.EventoRequestDTO;
import com.behoh.events.dto.EventoResponseDTO;
import com.behoh.events.model.Evento;

@Mapper(componentModel = "spring")
public interface EventoMapper {

    EventoResponseDTO toResponseDTO(Evento evento);

    @Mapping(target = "id", ignore = true)
    Evento toEvento(EventoRequestDTO dto);

    List<EventoResponseDTO> toResponseDTOList(List<Evento> eventos);

}
