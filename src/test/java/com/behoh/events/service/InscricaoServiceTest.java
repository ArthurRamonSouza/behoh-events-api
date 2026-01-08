package com.behoh.events.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.behoh.events.dto.inscricao.InscricaoRequestDTO;
import com.behoh.events.dto.inscricao.InscricaoResponseDTO;
import com.behoh.events.exception.ResourceNotFoundException;
import com.behoh.events.mapper.InscricaoMapper;
import com.behoh.events.model.Evento;
import com.behoh.events.model.Usuario;
import com.behoh.events.model.Inscricao;
import com.behoh.events.model.InscricaoStatus;
import com.behoh.events.repository.EventoRepository;
import com.behoh.events.repository.InscricaoRepository;
import com.behoh.events.repository.UsuarioRepository;
import com.behoh.events.validator.cancelamento.CancelarInscricaoValidator;
import com.behoh.events.validator.entrada.EntradaEventoValidator;
import com.behoh.events.validator.inscricao.CriacaoValidator;

@ExtendWith(MockitoExtension.class)
class InscricaoServiceTest {

    @InjectMocks
    private InscricaoService service;

    @Mock
    private InscricaoRepository inscricaoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private EventoRepository eventoRepository;

    @Mock
    private InscricaoMapper inscricaoMapper;

    @Mock
    private List<CriacaoValidator> criacaoValidators;

    @Mock
    private List<EntradaEventoValidator> entradaEventoValidators;

    @Mock
    private List<CancelarInscricaoValidator> cancelarInscricaoValidators;

    @Test
    void deveCriarInscricaoQuandoDadosValidos() {
        Usuario usuario = Usuario.builder()
        .id(1L)
        .nome("Arthur Ramon")
        .build();

        Evento evento = Evento.builder()
        .id(1L)
        .nome("Festa da Firma")
        .vagas(10)
        .dataInicio(LocalDateTime.now())
        .dataFim(LocalDateTime.now()
        .plusHours(5))
        .build();

        Inscricao inscricao = Inscricao.builder()
        .usuario(usuario)
        .evento(evento)
        .entradaRealizada(false)
        .dataInscricao(LocalDateTime.now())
        .build();

        InscricaoResponseDTO responseDTO = new InscricaoResponseDTO(
            usuario.getId(), 
            evento.getId(), 
            false,
            InscricaoStatus.ATIVA,
            inscricao.getDataInscricao()
        );

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(eventoRepository.findById(1L)).thenReturn(Optional.of(evento));
        when(inscricaoRepository.save(any(Inscricao.class))).thenReturn(inscricao);
        when(inscricaoMapper.entityToResponseDto(any(Inscricao.class))).thenReturn(responseDTO);

        InscricaoRequestDTO inscricaoRequest = new InscricaoRequestDTO(usuario.getId(), evento.getId());
        InscricaoResponseDTO response = service.criar(inscricaoRequest);

        assertNotNull(response);
        assertNotNull(response.usuarioId());
        assertNotNull(response.eventoId());
    }

    @Test
    void deveLancarExcecaoQuandoUsuarioNaoExiste() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.empty());

        InscricaoRequestDTO request = new InscricaoRequestDTO(1L, 1L);

        assertThrows(ResourceNotFoundException.class, () -> service.criar(request));
    }

    @Test
    void deveLancarExcecaoQuandoEventoNaoExiste() {
        Usuario usuario = Usuario.builder().id(1L).nome("Arthur Ramon").build();

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(eventoRepository.findById(1L)).thenReturn(Optional.empty());

        InscricaoRequestDTO request = new InscricaoRequestDTO(1L, 1L);

        assertThrows(ResourceNotFoundException.class, () -> service.criar(request));
    }

    @Test
    void deveRegistrarEntradaComSucesso() {
        Usuario usuario = Usuario.builder()
        .id(1L)
        .nome("Arthur")
        .build();

        Evento evento = Evento.builder()
        .id(1L)
        .dataInicio(LocalDateTime.now().minusMinutes(30))
        .dataFim(LocalDateTime.now().plusHours(1))
        .build();

        Inscricao inscricao = Inscricao.builder()
        .usuario(usuario)
        .evento(evento)
        .entradaRealizada(false)
        .build();

        InscricaoResponseDTO responseDTO = new InscricaoResponseDTO(1L, 1L, true, InscricaoStatus.ATIVA, LocalDateTime.now());

        when(inscricaoRepository.findByUsuarioIdAndEventoId(1L, 1L)).thenReturn(Optional.of(inscricao));
        when(inscricaoMapper.entityToResponseDto(inscricao)).thenReturn(responseDTO);

        InscricaoResponseDTO response = service.registrarEntrada(1L, 1L);

        assertNotNull(response);
        assertTrue(response.entradaRealizada());
    }

    @Test
    void deveCancelarInscricaoComSucesso() {
        Inscricao inscricao = Inscricao.builder().build();

        when(inscricaoRepository.findByUsuarioIdAndEventoId(1L, 1L)).thenReturn(Optional.of(inscricao));

        service.cancelarInscricao(1L, 1L);

        assertEquals(InscricaoStatus.CANCELADA, inscricao.getStatus());
        verify(inscricaoRepository, never()).delete(any());
    }

}
