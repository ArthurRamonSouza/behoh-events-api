package com.behoh.events.validator.inscricao;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Usuario;
import com.behoh.events.repository.ReservaRepository;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class DuplicidadeReservaValidator implements CriacaoValidator {

    private final ReservaRepository reservaRepository;

    @Override
    public void validar(Usuario usuario, Evento evento) {
        if (reservaRepository.existsByUsuarioIdAndEventoId(usuario.getId(), evento.getId())) {
            throw new BusinessException("Reserva", "O usuário já tem reserva neste evento.");
        }
    }
}