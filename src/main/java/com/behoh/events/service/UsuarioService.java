package com.behoh.events.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.behoh.events.dto.UsuarioRequestDTO;
import com.behoh.events.dto.UsuarioResponseDTO;
import com.behoh.events.mapper.UsuarioMapper;
import com.behoh.events.model.Usuario;
import com.behoh.events.repository.UsuarioRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Transactional()
    public UsuarioResponseDTO criar(UsuarioRequestDTO usuarioRequest) {
        Usuario usuario = usuarioMapper.toEntity(usuarioRequest);
        usuario = usuarioRepository.save(usuario);
        return usuarioMapper.toResponseDTO(usuario); 
    }

}
