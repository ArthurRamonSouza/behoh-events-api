package com.behoh.events.validator.inscricao;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Usuario;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EventoIniciadoValidator implements CriacaoValidator{

    @Override
    public void validar(Usuario usuario, Evento evento) {
        if (LocalDateTime.now().isAfter(evento.getDataInicio())) {
            throw new BusinessException("Evento", "Evento já iniciou.");
        }
    }

}
