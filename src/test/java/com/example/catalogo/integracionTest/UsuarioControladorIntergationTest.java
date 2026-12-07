package com.example.catalogo.integracionTest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dtos.UsuarioDTO;
import com.example.catalogo.servicio.entidades.Usuario;
import com.google.gson.Gson;

import jakarta.transaction.Transactional;

@SpringBootTest
@ActiveProfiles("Test")
@AutoConfigureMockMvc
@Transactional
public class UsuarioControladorIntergationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RepositorioUsuario repositorioUsuario;

    @Test
    void agregarUsuarioIntegrationTest() throws Exception {

        // no necesitamos dependencias de tablas secundarias

        UsuarioDTO user = new UsuarioDTO("null", " null", " null", "null");

        Gson gson = new Gson();
        String json = gson.toJson(user);

        mockMvc.perform(post("/api/usuario/registro")
                .contentType(MediaType.APPLICATION_JSON) // Confirmamos que el tipo de contenido es JSON
                .content(json))
                .andExpect(status().is2xxSuccessful())
                .andExpect(jsonPath("$").value(true));
    }

    @Test
    void recuperaUsuario() throws Exception{
        Usuario user = new Usuario("Rodrigo", "null","Administrador","1");
        repositorioUsuario.save(user);

        mockMvc.perform(get("/api/usuario/recuperaUsuario")
                .param("idUsuario", "1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombreUsuario").value("Rodrigo"))
                .andExpect(jsonPath("$.rolUsuario").value("Administrador"));
    }

}
