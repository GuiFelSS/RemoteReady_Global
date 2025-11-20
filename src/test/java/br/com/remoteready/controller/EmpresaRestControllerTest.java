package br.com.remoteready.controller;

import br.com.remoteready.model.Empresa;
import br.com.remoteready.repository.EmpresaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EmpresaRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmpresaRepository empresaRepository;

    @BeforeEach
    void setup() {
        empresaRepository.deleteAll();
    }

    @Test
    @DisplayName("GET /api/companies - Deve listar empresas cadastradas")
    void deveListarEmpresas() throws Exception {
        // 1. Popula o banco H2
        Empresa empresa = new Empresa(
                "Tech Remote",
                "Empresa foca em trabalho remoto",
                "TI",
                "Y", // Hiring Now
                "http://logo.com",
                "http://site.com",
                LocalDateTime.now()
        );
        empresaRepository.save(empresa);

        // 2. Faz a requisição GET e valida o retorno
        mockMvc.perform(get("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1))) // Espera 1 item na lista
                .andExpect(jsonPath("$[0].nomeEmpresa", is("Tech Remote")))
                .andExpect(jsonPath("$[0].hiringNow", is("Y")));
    }
}
