package com.behoh.events.validator.cancelamento;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Inscricao;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EntradaRealizadaValidator implements CancelarInscricaoValidator {

    @Override
    public void validar(Inscricao inscricao) {
        if (inscricao.isEntradaRealizada()) {
            throw new BusinessException("Inscricao", "Não é possível cancelar uma inscrição após a realização do check-in.");
        }
    }

}
