package com.behoh.events.validator.inscricao;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Usuario;
import com.behoh.events.repository.InscricaoRepository;
import com.behoh.events.repository.ReservaRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LimiteVagasValidator implements CriacaoValidator {

    private final InscricaoRepository inscricaoRepository;
    private final ReservaRepository reservaRepository;

    @Override
    public void validar(Usuario usuario, Evento evento) {
        Long qtdInscritos = inscricaoRepository.countByEventoId(evento.getId());
        
        Long qtdReservas = reservaRepository.countByEventoId(evento.getId());

        if (qtdInscritos + qtdReservas >= evento.getVagas()) {
            throw new BusinessException("Inscricao", "Evento sem vagas disponíveis.");
        }
    }

}
