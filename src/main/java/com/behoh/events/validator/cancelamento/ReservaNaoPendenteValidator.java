package com.behoh.events.validator.cancelamento;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Reserva;
import com.behoh.events.model.ReservaStatus;
import com.behoh.events.validator.conversao.ConversaoReservaInscricaoValidator;

public class ReservaNaoPendenteValidator implements CancelarReservaValidator, ConversaoReservaInscricaoValidator {

    @Override
    public void validar(Reserva reserva) {
        if (reserva.getStatus() != ReservaStatus.PENDENTE) {
            throw new BusinessException("Reserva", "Reserva não está pendente.");
        }
    }

}
