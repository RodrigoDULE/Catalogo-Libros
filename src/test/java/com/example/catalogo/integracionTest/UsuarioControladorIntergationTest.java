package com.example.catalogo.integracionTest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.example.catalogo.dtos.UsuarioDTO;
import com.google.gson.Gson;

import jakarta.transaction.Transactional;

@SpringBootTest
@ActiveProfiles("Test")
@AutoConfigureMockMvc
@Transactional
public class UsuarioControladorIntergationTest {

    @Autowired
    private MockMvc mockMvc;
    
    @Test
    void agregarUsuarioIntegrationTest() throws Exception{

        //no necesitamos dependencias de tablas secundarias
        
        UsuarioDTO user = new UsuarioDTO("null"," null"," null", "null");
        
        Gson gson = new Gson();
        String json = gson.toJson(user);
        
        mockMvc.perform(post("/api/usuario/registro")
                .contentType(MediaType.APPLICATION_JSON) // Confirmamos que el tipo de contenido es JSON
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$"). value(true));
    }


}
