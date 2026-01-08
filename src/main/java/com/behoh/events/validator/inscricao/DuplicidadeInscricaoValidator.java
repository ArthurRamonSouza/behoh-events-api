package com.behoh.events.validator.inscricao;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Usuario;
import com.behoh.events.repository.InscricaoRepository;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class DuplicidadeInscricaoValidator implements CriacaoValidator {

    private final InscricaoRepository inscricaoRepository;

    @Override
    public void validar(Usuario usuario, Evento evento) {
        if (inscricaoRepository.existsByUsuarioIdAndEventoId(usuario.getId(), evento.getId())) {
            throw new BusinessException("Inscricao", "O usuário já está inscrito neste evento.");
        }
    }
}