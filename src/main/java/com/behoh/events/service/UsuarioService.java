package com.behoh.events.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.behoh.events.dto.usuario.UsuarioRequestDTO;
import com.behoh.events.dto.usuario.UsuarioResponseDTO;
import com.behoh.events.dto.usuario.UsuarioUpdateDTO;
import com.behoh.events.exception.ResourceNotFoundException;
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
    
    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Long id){
        return usuarioRepository.findById(id)
        .map(usuarioMapper::toResponseDTO)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", "ID", id));
    }

    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> listar(Pageable pageable) {
        Page<Usuario> usuarios = usuarioRepository.findAll(pageable);
        return usuarios.map(usuarioMapper::toResponseDTO);
    }

    private Usuario buscarEntidadePorId(Long id) {
        return usuarioRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", "ID", id));
    }

    @Transactional
    public UsuarioResponseDTO atualizar(Long id, UsuarioUpdateDTO usuarioUpdate) {
        Usuario usuarioExistente = this.buscarEntidadePorId(id);
        usuarioMapper.updateEntityFromDto(usuarioUpdate, usuarioExistente);
        usuarioExistente = usuarioRepository.save(usuarioExistente);
        return usuarioMapper.toResponseDTO(usuarioExistente);
    }

    @Transactional
    public void deletar(Long id) {
        Usuario usuarioExistente = this.buscarEntidadePorId(id);
        usuarioRepository.delete(usuarioExistente);
    }

}
