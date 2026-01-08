package com.behoh.events.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.behoh.events.model.Reserva;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    Long countByEventoId(Long eventoId);
  
    Page<Reserva> findByUsuarioId(Long usuarioId, Pageable pageable);

    Page<Reserva> findByEventoId(Long eventoId, Pageable pageable);

    Optional<Reserva> findByUsuarioIdAndEventoId(Long usuarioId, Long eventoId);

    boolean existsByUsuarioIdAndEventoId(Long usuarioId, Long eventoId);
}
