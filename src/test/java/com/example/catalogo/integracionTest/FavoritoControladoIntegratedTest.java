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

import com.example.catalogo.dato.RepositorioFavorito;
import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.servicio.entidades.Favorito;
import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.Usuario;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.hamcrest.Matchers.hasSize;

//usamo archivo JSON

import jakarta.transaction.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("Test")
public class FavoritoControladoIntegratedTest {
    @Autowired
    private repositorioLibros repositorioLibro;
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    RepositorioUsuario repositorioUsuario;

    @Autowired
    private RepositorioFavorito repositorioFavorito;

    @Test
    void agregaLibroFavoritoIntegratedTest() throws Exception {
        Libro l1 = new Libro("Rodrigo", null, 0, null, null, 0);
        repositorioLibro.save(l1);
        // 1. Construyes el JSON que representa tu FavoritoDTO
        Long idReal = l1.getIdLibro(); // Ajusta este método a como se llame en tu entidad

        // 3. Preparamos el Usuario para que no sea null
        Usuario usuarioPrueba = new Usuario("Rdorigo", "Juan", "Mismo", null);
        usuarioPrueba.setauth0ID("rodl05"); // Asignamos el mismo ID que usaremos en el JSON
        // ... setea otros campos obligatorios que tenga tu entidad Usuario (nombre,
        // correo, etc.)
        repositorioUsuario.save(usuarioPrueba);
        // 2. Construyes el JSON usando el ID del libro que acabas de guardar
        String cuerpoJson = """
                {
                    "idLibroAgregar": %d,
                    "auth0ID": "rodl05"
                }
                """.formatted(idReal);

        mockMvc.perform(post("/agregarfavorito/libfav")
                .with(jwt())
                .contentType(MediaType.APPLICATION_JSON) // Confirmamos que el tipo de contenido es JSON
                .content(cuerpoJson)) // 2. Insertamos el JSON en el body de la petición
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(true));
    }

    @Test
    void recuperaFavoritosIntegrationTest() throws Exception {
        // deb haber un cliente y un libro dentro de la bd
        Libro li = new Libro("Rodrigo", null, 0, null, null, 0);
        Usuario user = new Usuario("Rodrigo", "null", "null", null);
        Favorito fav = new Favorito();
        fav.setLibros(li);
        user.setFavorito(fav);
        user.setauth0ID("Usuario1");

        repositorioLibro.save(li);
        repositorioUsuario.save(user);
        repositorioFavorito.save(fav);

        mockMvc.perform(get("/agregarfavorito/recupera")
                .with(jwt())
                .param("auth0ID", "Usuario1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].titulo").value("Rodrigo"));
    }

    @Test
    void eliminarLibroFavoritoIntegrationTest() throws Exception {
        // deb haber un cliente y un libro dentro de la bd
        Libro li = new Libro("Rodrigo", null, 0, null, null, 0);
        Usuario user = new Usuario("Rodrigo", "null", "null", null);
        Favorito fav = new Favorito();
        fav.setLibros(li);
        user.setFavorito(fav);
        user.setauth0ID("Usuario1");

        repositorioLibro.save(li);
        repositorioUsuario.save(user);
        repositorioFavorito.save(fav);

        mockMvc.perform(delete("/agregarfavorito/eliminarLibro")
                .with(jwt())
                .param("auth0ID", "Usuario1")
                .param("idLibroAgregar", li.getIdLibro().toString())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(true));
    }
}
