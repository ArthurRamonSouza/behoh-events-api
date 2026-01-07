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
    
    private Usuario buscarEntidadePorId(Long id) {
        return usuarioRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", "ID", id));
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Long id){
        return usuarioMapper.toResponseDTO(this.buscarEntidadePorId(id));
    }

    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> buscarTodos(Pageable pageable) {
        Page<Usuario> usuarios = usuarioRepository.findAll(pageable);
        return usuarios.map(usuarioMapper::toResponseDTO);
    }

    @Transactional
    public UsuarioResponseDTO atualizar(Long id, UsuarioUpdateDTO usuarioUpdate) {
        Usuario usuarioExistente = this.buscarEntidadePorId(id);
        usuarioMapper.updateEntityFromDto(usuarioUpdate, usuarioExistente);
        return usuarioMapper.toResponseDTO(usuarioExistente);
    }

    @Transactional
    public void deletar(Long id) {
        usuarioRepository.delete(this.buscarEntidadePorId(id));
    }

}
