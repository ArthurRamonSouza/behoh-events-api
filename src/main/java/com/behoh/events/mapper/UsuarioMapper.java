package com.behoh.events.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.behoh.events.dto.usuario.UsuarioRequestDTO;
import com.behoh.events.dto.usuario.UsuarioResponseDTO;
import com.behoh.events.dto.usuario.UsuarioUpdateDTO;
import com.behoh.events.model.Usuario;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    UsuarioResponseDTO toResponseDTO(Usuario usuario);

    @Mapping(target = "id", ignore = true)
    Usuario toEntity(UsuarioRequestDTO dto);
    
    List<UsuarioResponseDTO> toResponseDTOList(List<Usuario> usuarios);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(
            UsuarioUpdateDTO dto,
            @MappingTarget Usuario usuario
    );
}