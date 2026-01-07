package com.behoh.events.validator.entrada;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import com.behoh.events.exception.BusinessException;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Inscricao;

class HorarioEntradaValidatorTest {

    private final HorarioEntradaValidator validator = new HorarioEntradaValidator();

    @Test
    void devePermitirEntradaDentroDoHorarioPermitido() {
        LocalDateTime agora = LocalDateTime.now();

        Evento evento = Evento.builder()
        .dataInicio(agora.plusMinutes(30))
        .dataFim(agora.plusHours(5))
        .build();

        Inscricao inscricao = Inscricao.builder()
        .evento(evento)
        .build();

        assertDoesNotThrow(() -> validator.validar(inscricao));
        assertEquals(evento.getId(), inscricao.getEvento().getId());
    }

    @Test
    void deveBloquearEntradaAntesDoHorarioPermitido() {
        LocalDateTime agora = LocalDateTime.now();

        Evento evento = Evento.builder()
        .dataInicio(agora.plusHours(2))
        .dataFim(agora.plusHours(6))
        .build();

        Inscricao inscricao = Inscricao.builder()
        .evento(evento)
        .build();

        assertThrows(BusinessException.class, () -> validator.validar(inscricao));
    }

    @Test
    void deveBloquearEntradaAposHorarioPermitido() {
        LocalDateTime agora = LocalDateTime.now();

        Evento evento = Evento.builder()
        .dataInicio(agora.minusHours(5))
        .dataFim(agora.plusMinutes(30))
        .build();

        Inscricao inscricao = Inscricao.builder()
        .evento(evento)
        .build();

        assertThrows(BusinessException.class, () -> validator.validar(inscricao));
    }
}