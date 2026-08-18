package com.example.catalogo.serviciotest;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

@ExtendWith(MockitoExtension.class)
public class ServicioLibrosTest {
    @Mock
    private repositorioLibros repoLibro;

    @InjectMocks
    private ServicioLibro servLibros;

    @Test
    void librosDisponiblesVacio(){
        //Given: no hay nada dentro del repositorio de lbros
        //when(repoLibro.findAll()).thenReturn(Collections.emptyList()); //no existe nada dentro del repositorio
        when(repoLibro.findAll()).thenReturn(List.of()); //no existe nada dentro del repositorio
        //Collection -->Collections.sort(lista) proporciona metodos estaticos para manipular, ordenar, etc sobre estruturas de datos
        //List.of --> List.of("PENDIENTE", "EN_PROCESO") listas inmutables, se utiliza en un escenario donde se necesitan datos fijos o de lectura que no requiera modificacion 
        //when: voy a recuperar todos los libros dentro de la libreria
        List<Libro>libDisponibles = servLibros.librosDisponibles();
        
        //then: regresa null
        assertEquals(0, libDisponibles.size());
    }
    
    @Test
    void librosDisponiblesElementos(){
        //give: hay libros disponibles dentro de la base de datos
        Libro l = new Libro();
        l.setNombreLibro("100 años de soledad");
        when(repoLibro.findAll()).thenReturn(List.of(l)); //no existe nada dentro del repositorio
    
        //when: voya recuperar los libros dentro de la bd
        List<Libro> libros = servLibros.librosDisponibles();
        
        //then: se retorna una lista con elementos
        assertEquals(1, libros.size());
    }
    
}
