package com.behoh.events.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.behoh.events.dto.UsuarioRequestDTO;
import com.behoh.events.dto.UsuarioResponseDTO;
import com.behoh.events.model.Usuario;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    UsuarioResponseDTO toResponseDTO(Usuario usuario);

    @Mapping(target = "id", ignore = true)
    Usuario toEntity(UsuarioRequestDTO dto);
    
    List<UsuarioResponseDTO> toResponseDTOList(List<Usuario> usuarios);
}