package com.example.catalogo.servicio;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.servicio.entidades.Libro;

@Service
public class ServicioLibro {
    private final repositorioLibros repositorioLibros;

    public ServicioLibro(repositorioLibros repositorioLibros){
        this.repositorioLibros = repositorioLibros;
    }

    public List<Libro> librosDisponibles(){
        if(repositorioLibros.findAll().isEmpty()){
            return Collections.emptyList(); //retornamos una lista vacia
        }

        return repositorioLibros.findAll();
    }
}
