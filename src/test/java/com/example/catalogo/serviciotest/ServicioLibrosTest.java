package com.example.catalogo.serviciotest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.servicio.ServicioLibro;
import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.LibroDTO;

@ExtendWith(MockitoExtension.class)
public class ServicioLibrosTest {
    @Mock
    private repositorioLibros repoLibro;

    @InjectMocks
    private ServicioLibro servLibros;

    @Test
    void librosDisponiblesVacio() {
        // Given: no hay nada dentro del repositorio de lbros
        // when(repoLibro.findAll()).thenReturn(Collections.emptyList()); //no existe
        // nada dentro del repositorio
        when(repoLibro.findAll()).thenReturn(List.of()); // no existe nada dentro del repositorio
        // Collection -->Collections.sort(lista) proporciona metodos estaticos para
        // manipular, ordenar, etc sobre estruturas de datos
        // List.of --> List.of("PENDIENTE", "EN_PROCESO") listas inmutables, se utiliza
        // en un escenario donde se necesitan datos fijos o de lectura que no requiera
        // modificacion
        // when: voy a recuperar todos los libros dentro de la libreria
        List<LibroDTO> libDisponibles = servLibros.librosDisponibles();

        // then: regresa null
        assertEquals(0, libDisponibles.size());
    }

    @Test
    void librosDisponiblesElementos() {
        // give: hay libros disponibles dentro de la base de datos
        Libro l = new Libro();
        l.setnomLib("100 años de soledad");
        when(repoLibro.findAll()).thenReturn(List.of(l)); // no existe nada dentro del repositorio

        // when: voya recuperar los libros dentro de la bd
        List<LibroDTO> libros = servLibros.librosDisponibles();

        // then: se retorna una lista con elementos
        assertEquals(1, libros.size());
    }

    @Test
    void encuentraPorCriterioVacio() {
        // given: no hay libros disponibles segun el criterio que mande
        String criterio = "Alp";
        when(repoLibro.findByNomLibContainingIgnoreCase(criterio)).thenReturn(List.of());

        // when: voy a recuperar los libros el sistema manda una lista vacia
        List<LibroDTO> libro = servLibros.encuentraPorCriterio(criterio);

        // then: retorna una lista vacia
        assertEquals(0, libro.size());

    }

    @Test
    void encuentraPorCriterioDisponibles() {
        // given: no hay libros disponibles segun el criterio que mande
        String criterio = "Alp";
        Libro lib = new Libro();
        lib.setnomLib("alpa");
        when(repoLibro.findByNomLibContainingIgnoreCase(criterio)).thenReturn(List.of(lib));

        // when: voy a recuperar los libros el sistema manda una lista vacia
        List<LibroDTO> libro = servLibros.encuentraPorCriterio(criterio);

        // then: retorna una lista vacia
        assertEquals(1, libro.size());

    }

    @Test
    void encuentraDetallesLibroVacio() {
        long id = 1L;
        when(repoLibro.findByIdLibro(id)).thenReturn(null);

        LibroDTO lib = servLibros.encuentraDetallesLibro(id);

        assertNull(lib);
    }

    @Test
    void encuentraDetallesLibro() {
        long id = 1L;
        Libro l = new Libro();
        when(repoLibro.findByIdLibro(id)).thenReturn(l);

        LibroDTO lib = servLibros.encuentraDetallesLibro(id);

        assertNotNull(lib);
    }
}
