package com.behoh.events.validator.inscricao;

import com.behoh.events.model.Evento;
import com.behoh.events.model.Usuario;

public interface CriacaoValidator {
    
    void validar(Usuario usuario, Evento evento);

}
