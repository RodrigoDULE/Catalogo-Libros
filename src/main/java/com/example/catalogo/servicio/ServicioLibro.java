package com.example.catalogo.servicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.LibroDTO;

@Service
public class ServicioLibro {
    private final repositorioLibros repositorioLibros;

    public ServicioLibro(repositorioLibros repositorioLibros) {
        this.repositorioLibros = repositorioLibros;
    }

    public List<LibroDTO> librosDisponibles() {
        List<Libro> disponibles = repositorioLibros.findAll();
        if (disponibles.isEmpty()) {
            return Collections.emptyList(); // retornamos una lista vacia
        }

        List<LibroDTO> librosfrontend = new ArrayList<>();

        disponibles.forEach(lib -> {
            System.out.println("Libro enviado a la petición: " + lib);
            // por cada libro que este contenido en libDispon
            librosfrontend.add(new LibroDTO(lib.getIdLibro(), lib.getnomLib(), lib.getAutorLibro(), lib.getPrecio(), lib.getImagen(), lib.getSinopsis()));
        });

        return librosfrontend;
    }

    public List<LibroDTO> encuentraPorCriterio(String criterio) {
        List<Libro> disponibles = repositorioLibros.findByNomLibContainingIgnoreCase(criterio);
        if (disponibles.isEmpty()) {
            return Collections.emptyList(); // retornamos una lista vacia
        }
        List<LibroDTO> librosfrontend = new ArrayList<>();
        disponibles.forEach(lib -> {
            System.out.println("Libro enviado a la petición: " + lib);
            // por cada libro que este contenido en libDispon
            librosfrontend.add(new LibroDTO(lib.getIdLibro(), lib.getnomLib(), lib.getAutorLibro(), lib.getPrecio(),
                    lib.getImagen(), lib.getSinopsis()));
        });

        return librosfrontend;
    }

    public LibroDTO encuentraDetallesLibro(long id){
        Libro libroDetalle = repositorioLibros.findByIdLibro(id);

        if(libroDetalle == null){
            return null;
        }

        return new LibroDTO(libroDetalle.getIdLibro(),libroDetalle.getnomLib(), libroDetalle.getAutorLibro(), libroDetalle.getPrecio(),libroDetalle.getImagen(), libroDetalle.getSinopsis());
    }

}
