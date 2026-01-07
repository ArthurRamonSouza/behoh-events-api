package com.behoh.events.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.behoh.events.dto.evento.EventoRequestDTO;
import com.behoh.events.dto.evento.EventoResponseDTO;
import com.behoh.events.dto.evento.EventoUpdateDTO;
import com.behoh.events.model.Evento;

@Mapper(componentModel = "spring")
public interface EventoMapper {

    EventoResponseDTO toResponseDTO(Evento evento);

    @Mapping(target = "id", ignore = true)
    Evento toEvento(EventoRequestDTO dto);

    List<EventoResponseDTO> toResponseDTOList(List<Evento> eventos);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(EventoUpdateDTO dto, @MappingTarget Evento evento);

}
