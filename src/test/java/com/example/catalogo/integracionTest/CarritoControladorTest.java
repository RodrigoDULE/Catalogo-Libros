package com.example.catalogo.integracionTest;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import com.example.catalogo.dato.RepositorioCarritoCompras;
import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dato.RepositorioUsuarioCarrito;
import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.servicio.entidades.CarritoCompras;
import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.Usuario;
import com.example.catalogo.servicio.entidades.UsuarioCarrito;

import jakarta.transaction.Transactional;

@SpringBootTest
@ActiveProfiles("Test")
@Transactional
@AutoConfigureMockMvc
public class CarritoControladorTest {

    @Autowired
    private repositorioLibros repositorioLibros;
    @Autowired
    private RepositorioUsuario repositorioUsuario;
    @Autowired
    private RepositorioCarritoCompras repositorioCarritoCompras;
    @Autowired
    private RepositorioUsuarioCarrito repositorioUsuarioCarrito;
    @Autowired
    private MockMvc mockMvc;

    @Test
    void agregaLibroCarritoRequiereAutenticacion() throws Exception {
        mockMvc.perform(post("/api/carritoCompra/agregaCarrito")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "idUsuario": "1",
                          "idLibro": 1,
                          "cantidadxUnidad": 1,
                          "precioXUnidad": 1.0
                        }
                        """))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void borraLibroCarritoTest() throws Exception{
        // agregamos un libro dentro de repositorio, tambien agregamos un usuario, un
        // carrito y los enlazamos
        Usuario user = new Usuario("null", " null", " null", "1");
        Libro libro = new Libro("null", " null", 0, " null", "null", 0);
        CarritoCompras carrito = new CarritoCompras();
        UsuarioCarrito intermedia = new UsuarioCarrito();

        user.setCarritoCompra(carrito);
        intermedia.setcarritoInter(carrito);
        intermedia.setlibroInter(libro);
        
        carrito.setUsuarioCarrito(intermedia);
        
        repositorioUsuario.save(user);
        repositorioLibros.save(libro);
        repositorioCarritoCompras.save(carrito);
        repositorioUsuarioCarrito.save(intermedia);

        mockMvc.perform(delete("/api/carritoCompra/borraLibroCarrito")
                .param("Auth0ID", "1")
                .param("idLibro", "1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(true));
    }

}
