package com.behoh.events.validator.entrada; // Ajustado para o pacote de entrada

import java.time.LocalDateTime;
import org.springframework.stereotype.Component;
import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Inscricao;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class HorarioEntradaValidator implements EntradaEventoValidator {

    @Override
    public void validar(Inscricao inscricao) {
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime inicioPermitido = inscricao.getEvento().getDataInicio().minusHours(1);
        LocalDateTime fimPermitido = inscricao.getEvento().getDataFim().minusHours(1);

        if (agora.isBefore(inicioPermitido) || agora.isAfter(fimPermitido)) {
            throw new BusinessException("Evento", "A entrada só é permitida entre 1h antes do início e término do evento.");
        }
    }
}