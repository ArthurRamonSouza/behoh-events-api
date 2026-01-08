package com.behoh.events.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.behoh.events.dto.reserva.ReservaRequestDTO;
import com.behoh.events.dto.reserva.ReservaResponseDTO;
import com.behoh.events.dto.reserva.ReservaUpdateDTO;
import com.behoh.events.model.Reserva;

@Mapper(componentModel = "spring")
public interface ReservaMapper {

    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source= "evento.id", target = "eventoId")
    ReservaResponseDTO entityToResponseDto(Reserva reserva);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "evento", ignore = true)
    @Mapping(target = "dataReserva", ignore = true)
    @Mapping(target = "status", ignore = true)
    Reserva requestDtoToEntity(ReservaRequestDTO reservaRequest);

    List<ReservaResponseDTO> entityentityToResponseDtoList(List<Reserva> reservas);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "evento", ignore = true)
    void updateEntityFromUpdateDto(ReservaUpdateDTO dto, @MappingTarget Reserva reserva);

}
