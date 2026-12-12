package com.example.catalogo.serviciotest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.dtos.LibroAgregarAdmin;
import com.example.catalogo.dtos.LibroDTO;
import com.example.catalogo.servicio.ServicioLibro;
import com.example.catalogo.servicio.entidades.Libro;

@ExtendWith(MockitoExtension.class)
public class ServicioLibrosTest {
    @Mock
    private repositorioLibros repoLibro;

    @InjectMocks
    private ServicioLibro servLibros;


    @Test
    void librosDisponiblesPaginaLLena(){
        //when: quiero ver libros segun la pagina que escoja
        int pagina = 0;
        int tamañoLista = 10;

        Libro libro1 = new Libro();
        libro1.setnomLib("El Señor de los Anillos");
        
        Libro libro2 = new Libro();
        libro2.setnomLib("Harry Potter");

        //List<Libro> listaFalsa = Arrays.asList(libro1, libro2);
        List<Libro> listaFalsa = List.of(libro1, libro2);
        Page<Libro> pagianfalsa = new PageImpl<>(listaFalsa);
        Pageable configuracion = PageRequest.of(pagina, tamañoLista);

        when(repoLibro.findAll(configuracion)).thenReturn(pagianfalsa);
        //simulamos el funcionamiento del respositorio

        //when 
        Page<LibroDTO> libro = servLibros.librosDisponibles(pagina, tamañoLista);

        //then
        assertEquals(2, libro.getSize());
    }
    
    @Test
    void librosDisponiblesPaginaVacia(){
        //when: quiero ver libros segun la pagina que escoja
        int pagina = 0;
        int tamañoLista = 10;

        //List<Libro> listaFalsa = Arrays.asList(libro1, libro2);
        List<Libro> listaFalsa = List.of();
        Page<Libro> pagianfalsa = new PageImpl<>(listaFalsa);
        Pageable configuracion = PageRequest.of(pagina, tamañoLista);

        when(repoLibro.findAll(configuracion)).thenReturn(pagianfalsa);
        //simulamos el funcionamiento del respositorio

        //when 
        Page<LibroDTO> libro = servLibros.librosDisponibles(pagina, tamañoLista);

        //then
        assertEquals(0, libro.getSize());
    }

    @Test 
    void agregarLibroAdministrador(){
        LibroAgregarAdmin nuevo = new LibroAgregarAdmin("Romeo y JUlieta", "Perez", 10," null", "Un dia se casaron y vivieron felices para siempre", 10);

        boolean agregado = servLibros.agregaLibroAdmin(nuevo);

        assertTrue(agregado);
    }

    @Test
    void libroAleatorioTest(){
        Libro libro = new Libro("null"," null", 0," null"," null", 0);
        Libro libro2 = new Libro("2","2", 0," null"," null", 0);
        
        /*
        List<Libro> listPrueba = new ArrayList<>();
        listPrueba.add(libro2);
        listPrueba.add(libro);
        when(repoLibro.findByRandomLibro()).thenReturn(listPrueba);
        */
        when(repoLibro.findByRandomLibro()).thenReturn(List.of(libro, libro2));

        List<LibroDTO> response = servLibros.libroAleatorio();

        assertEquals(2, response.size());
    }

    
}
