package com.behoh.events.e2e;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;

import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Disabled
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Testcontainers
@ActiveProfiles("test")
class InscricaoE2ETest {

    @SuppressWarnings("resource")
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
    .withDatabaseName("testdb")
    .withUsername("test")
    .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        postgres.start();
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    @Test
    void fluxoCompletoCriarUsuarioEventoInscricaoEEntrada() throws Exception {

        String usuarioPayload = """
            {
              "nome": "Arthur Ramon"
            }
        """;

        String usuarioResponse = mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(usuarioPayload))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

        Long usuarioId = JsonPath.read(usuarioResponse, "$.id");

        String eventoPayload = """
            {
              "nome": "Festa da Firma",
              "vagas": 10,
              "dataInicio": "%s",
              "dataFim": "%s"
            }
        """.formatted(
            LocalDateTime.now().plusHours(2).format(formatter),
            LocalDateTime.now().plusHours(6).format(formatter)
        );

        String eventoResponse = mockMvc.perform(post("/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(eventoPayload))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

        Long eventoId = JsonPath.read(eventoResponse, "$.id");

        String inscricaoPayload = """
            {
              "usuarioId": %d,
              "eventoId": %d
            }
        """.formatted(usuarioId, eventoId);

        mockMvc.perform(post("/inscricoes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(inscricaoPayload))
            .andExpect(status().isCreated());

        mockMvc.perform(put("/inscricoes/usuario/{usuarioId}/evento/{eventoId}/check-in",
                usuarioId, eventoId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.entradaRealizada").value(true));
    }
}
