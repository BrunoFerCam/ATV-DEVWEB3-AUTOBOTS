package com.comunicacao.sistema;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class EndpointsIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    private String token() throws Exception {
        String response = mockMvc.perform(post("/login")
                .contentType(APPLICATION_JSON)
                .content("{\"username\":\"user\"}"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return response;
    }

    @Test
    void clientesEndpointShouldBeAvailable() throws Exception {
        mockMvc.perform(get("/clientes/empresa/1")
                .header("Authorization", "Bearer " + token()))
                .andExpect(status().isOk());
    }

    @Test
    void funcionariosEndpointShouldBeAvailable() throws Exception {
        mockMvc.perform(get("/funcionarios/empresa/1")
                .header("Authorization", "Bearer " + token()))
                .andExpect(status().isOk());
    }

    @Test
    void produtosEndpointShouldBeAvailable() throws Exception {
        mockMvc.perform(get("/produtos-servicos/empresa/1")
                .header("Authorization", "Bearer " + token()))
                .andExpect(status().isOk());
    }

    @Test
    void veiculosEndpointShouldBeAvailable() throws Exception {
        mockMvc.perform(get("/veiculos/empresa/1")
                .header("Authorization", "Bearer " + token()))
                .andExpect(status().isOk());
    }

    @Test
    void vendasEndpointShouldBeAvailable() throws Exception {
        mockMvc.perform(get("/vendas/empresa/1")
                .header("Authorization", "Bearer " + token()))
                .andExpect(status().isOk());
    }
}
