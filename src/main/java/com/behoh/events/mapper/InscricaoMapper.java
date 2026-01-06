package com.behoh.events.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.behoh.events.dto.InscricaoRequestDTO;
import com.behoh.events.dto.InscricaoResponseDTO;
import com.behoh.events.model.Inscricao;

@Mapper(componentModel = "spring")
public interface InscricaoMapper {

    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "evento.id", target = "eventoId")
    InscricaoResponseDTO toResponseDTO(Inscricao inscricao);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "evento", ignore = true)
    @Mapping(target = "entradaRealizada", ignore = true)
    @Mapping(target = "dataInscricao", ignore = true)
    Inscricao toInscricao(InscricaoRequestDTO dto);

    List<InscricaoResponseDTO> toResponseDTOList(List<Inscricao> inscricoes);

}
