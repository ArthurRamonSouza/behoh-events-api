package com.behoh.events.validator.inscricao;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Usuario;
import com.behoh.events.service.InscricaoService;
import com.behoh.events.service.ReservaService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LimiteVagasValidator implements CriacaoValidator {

    private final InscricaoService inscricaoService;
    private final ReservaService reservaService;

    @Override
    public void validar(Usuario usuario, Evento evento) {
        Long qtdInscritos = inscricaoService.qtdInscritosPorEvento(evento.getId());
        
        Long qtdReservas = reservaService.qtdReservasPorEvento(evento.getId());

        if (qtdInscritos + qtdReservas >= evento.getVagas()) {
            throw new BusinessException("Inscricao", "Evento sem vagas disponíveis.");
        }
    }

}
