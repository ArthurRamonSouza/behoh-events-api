package com.behoh.events.validator.cancelamento;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Inscricao;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EventoFinalizadoValidator implements CancelarInscricaoValidator {

    public void validar(Inscricao inscricao) {
        if (LocalDateTime.now().isAfter(inscricao.getEvento().getDataFim())) {
            throw new BusinessException("Inscricao", "Não é possível cancelar inscrições de eventos já encerrados.");
        }
    }

}
