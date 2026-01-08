package com.behoh.events.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.behoh.events.model.Inscricao;

@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {

    Long countByEventoId(Long eventoId);
  
    Page<Inscricao> findByUsuarioId(Long usuarioId, Pageable pageable);

    Page<Inscricao> findByEventoId(Long eventoId, Pageable pageable);

    Optional<Inscricao> findByUsuarioIdAndEventoId(Long usuarioId, Long eventoId);

    boolean existsByUsuarioIdAndEventoId(Long usuarioId, Long eventoId);

}
