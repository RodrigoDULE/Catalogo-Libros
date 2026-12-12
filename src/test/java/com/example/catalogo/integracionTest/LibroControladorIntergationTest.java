package com.example.catalogo.integracionTest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.servicio.entidades.Libro;
import static org.hamcrest.Matchers.hasSize;

import jakarta.transaction.Transactional;

/**
 * LibroControladorIntergationTest
 * 
 * @author Rodrigo Duque León
 * @version 1.0
 * @since 2026
 */

@SpringBootTest
@AutoConfigureMockMvc // configura e inyecta el cliente mockito
@Transactional
@ActiveProfiles("test") // activa el repositorio de h2, aisal el entrorno, evita que las pruebas usen
                        // cong de produccion o desarrollo
public class LibroControladorIntergationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private repositorioLibros repositorioLibros;

    @Test
    void obtenerLibrosIntegrationTest() throws Exception {
        // guardamos libros dentro de la BD para que no regrese una lista vacia
        Libro l1 = new Libro("Alicia", "Rodrigo", 0, null, null, 0);
        Libro l2 = new Libro("Javier", "Rodrigo", 0, null, null, 0);

        repositorioLibros.save(l1);
        repositorioLibros.save(l2);

        mockMvc.perform(get("/api/controladorLibros/api/publica/todos")
                .param("numeroPagina", "0")
                .param("numeroLibros", "10")
                .contentType(MediaType.APPLICATION_JSON))
                // Verificamos que el código de respuesta HTTP sea 200 OK
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(2)))
                .andExpect(jsonPath("$.content[0].titulo").value("Alicia"))
                .andExpect(jsonPath("$.content[1].titulo").value("Javier"));
    }

    @Test
    void obtenerLibrosCriterioIntegration() throws Exception {
        Libro l = new Libro("Juan", null, 0, null, null, 0);
        // Agregamos al repositorio temporal
        repositorioLibros.save(l);

        mockMvc.perform(get("/api/controladorLibros/api/publica/buscar")
                .param("criterio", "Juan")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                // aqui no se usa content porque solo regresamos una lista completa de libros,
                // no una pagina con contenido
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].titulo").value("Juan"));
    }

    @Test
    void obtenerDetallesLibroIntegrationTest() throws Exception {
        Libro l1 = new Libro("Juan", null, 0, null, null, 0);

        repositorioLibros.save(l1);

        mockMvc.perform(get("/api/controladorLibros/api/publica/seleccionado")
                .param("idLibro", l1.getIdLibro().toString())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idLibro").value("1"));
    }

    @Test
    void obtenerFiltroxAutorIntegrationTest() throws Exception {
        Libro l1 = new Libro("Rodrigo", "Juan", 0, null, null, 0);
        Libro l3 = new Libro("Rodrigo1", "Juan", 0, null, null, 0);
        Libro l2 = new Libro("Rodrigo2", "Juan", 0, null, null, 0);

        repositorioLibros.save(l1);
        repositorioLibros.save(l2);
        repositorioLibros.save(l3);

        mockMvc.perform(get("/api/controladorLibros/api/publica/filtroxautor")
                .param("nombreAutor", "Juan")
                .param("cantidadLibros", "3")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(3)))
                .andExpect(jsonPath("$.content[0].autor").value("Juan"));
    }

    @Test
    void obtenerLibrosAleatoriosIntegration() throws Exception{
        Libro l1 = new Libro("Rodrigo", "Juan", 0, null, null, 0);
        Libro l3 = new Libro("Rodrigo1", "Juan", 0, null, null, 0);
        Libro l2 = new Libro("Rodrigo2", "Juan", 0, null, null, 0);

        repositorioLibros.save(l1);
        repositorioLibros.save(l2);
        repositorioLibros.save(l3);

        mockMvc.perform(get("/api/controladorLibros/api/publica/recomendado")
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(3)));
        //.andExpect(jsonPath("$[1].titulo").value("Rodrigo"));
    }
}
