package com.behoh.events.validator.inscricao;

import org.springframework.stereotype.Component;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Inscricao;
import com.behoh.events.model.InscricaoStatus;
import com.behoh.events.validator.cancelamento.CancelarInscricaoValidator;
import com.behoh.events.validator.entrada.EntradaEventoValidator;

@Component
public class InscricaoNaoCanceladaValidator implements EntradaEventoValidator, CancelarInscricaoValidator {

    @Override
    public void validar(Inscricao inscricao) {
        if (inscricao.getStatus() == InscricaoStatus.CANCELADA) {
            throw new BusinessException(
                "Inscricao",
                "Inscrição cancelada não pode ser alterada"
            );
        }
    }
}
