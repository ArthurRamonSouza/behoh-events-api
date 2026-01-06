package com.behoh.events.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.behoh.events.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {}
