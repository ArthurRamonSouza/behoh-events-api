package com.behoh.events.validator.inscricao;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Usuario;
import com.behoh.events.repository.InscricaoRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LimiteVagasValidator implements CriacaoValidator {

    private final InscricaoRepository inscricaoRepository;

    @Override
    public void validar(Usuario usuario, Evento evento) {
        Long registered = inscricaoRepository.countByEventoId(evento.getId());
        if (registered >= evento.getVagas()) {
            throw new BusinessException("Inscricao", "Evento sem vagas disponíveis.");
        }
    }

}
