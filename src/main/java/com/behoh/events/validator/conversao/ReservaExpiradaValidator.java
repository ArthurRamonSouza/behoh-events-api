package com.behoh.events.validator.conversao;

import java.time.LocalDateTime;

import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Reserva;
import com.behoh.events.model.ReservaStatus;

public class ReservaExpiradaValidator implements ConversaoReservaInscricaoValidator {

    @Override
    public void validar(Reserva reserva) {
        if (reserva.getDataExpiracao().isAfter(LocalDateTime.now())) {
            reserva.setStatus(ReservaStatus.EXPIRADA);
            throw new BusinessException("Reserva", "Esta reserva já expirou.");
        }
    }

}
