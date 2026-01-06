package com.behoh.events.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.behoh.events.model.Evento;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {}
