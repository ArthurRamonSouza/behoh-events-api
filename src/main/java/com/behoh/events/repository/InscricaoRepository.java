package com.behoh.events.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.behoh.events.model.Inscricao;

@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {

    Long countByEventoId(Long eventoId);
  
    List<Inscricao> findByUsuarioId(Long usuarioId);

    List<Inscricao> findByEventoId(Long eventoId);

    Optional<Inscricao> findByUsuarioIdAndEventoId(Long usuarioId, Long eventoId);

}