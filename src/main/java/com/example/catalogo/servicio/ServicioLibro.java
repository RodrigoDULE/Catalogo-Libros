package com.example.catalogo.servicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.dtos.LibroAgregarAdmin;
import com.example.catalogo.dtos.LibroDTO;
import com.example.catalogo.servicio.entidades.Libro;

@Service
public class ServicioLibro {
    private final repositorioLibros repositorioLibros;

    public ServicioLibro(repositorioLibros repositorioLibros) {
        this.repositorioLibros = repositorioLibros;
    }

    public Page<LibroDTO> librosDisponibles(int pagina, int numeroPaginas) {

        // 1. Declaramos la configuración de la paginación
        Pageable configuracion = PageRequest.of(pagina, numeroPaginas);

        // 2. Obtenemos la página original desde la base de datos
        Page<Libro> disponibles = repositorioLibros.findAll(configuracion);

        // 3. Convertimos la Page<Libro> a Page<LibroDTO> usando .map()
        Page<LibroDTO> librosfrontend = disponibles.map(lib -> {
            System.out.println("Libro enviado a la petición: " + lib);

            return new LibroDTO(
                    lib.getIdLibro(),
                    lib.getnomLib(),
                    lib.getAutorLibro(),
                    lib.getPrecio(),
                    lib.getImagen(),
                    lib.getSinopsis(),
                    lib.getDisponibles());
        });

        // 4. Retornamos la nueva página
        return librosfrontend;
    }

    public Page<LibroDTO> encuentraPorCriterio(String criterio, int pagina, int noLibros) {

        //configuracion de page
        Pageable configuracion = PageRequest.of(pagina, noLibros);
        Page<Libro> disponibles = repositorioLibros.findByNomLibContainingIgnoreCase(criterio, configuracion);
        if (disponibles.isEmpty()) {
            return null; // retornamos una lista vacia
        }

        // 3. Convertimos la Page<Libro> a Page<LibroDTO> usando .map()
        Page<LibroDTO> librosfrontend = disponibles.map(lib -> {
            System.out.println("Libro enviado a la petición: " + lib);

            return new LibroDTO(
                    lib.getIdLibro(),
                    lib.getnomLib(),
                    lib.getAutorLibro(),
                    lib.getPrecio(),
                    lib.getImagen(),
                    lib.getSinopsis(),
                    lib.getDisponibles());
        });

        // 4. Retornamos la nueva página
        return librosfrontend;
    }

    public LibroDTO encuentraDetallesLibro(long id) {
        Libro libroDetalle = repositorioLibros.findByIdLibro(id);

        if (libroDetalle == null) {
            return null;
        }

        return new LibroDTO(libroDetalle.getIdLibro(), libroDetalle.getnomLib(), libroDetalle.getAutorLibro(),
                libroDetalle.getPrecio(), libroDetalle.getImagen(), libroDetalle.getSinopsis(),
                libroDetalle.getDisponibles());
    }

    public Page<LibroDTO> recuperaLibrosAutor(String nombreAutor, int cantidadLibros) {
        Pageable configuracion = PageRequest.ofSize(cantidadLibros);
        Page<Libro> disponibles = repositorioLibros.findByAutorLibroContainingIgnoreCase(configuracion, nombreAutor);

        Page<LibroDTO> librosfrontend = disponibles.map(lib -> {
            System.out.println("Libro enviado a la petición: " + lib);

            return new LibroDTO(
                    lib.getIdLibro(),
                    lib.getnomLib(),
                    lib.getAutorLibro(),
                    lib.getPrecio(),
                    lib.getImagen(),
                    lib.getSinopsis(), lib.getDisponibles());
        });

        // 4. Retornamos la nueva página
        return librosfrontend;
    }

    public boolean agregaLibroAdmin(LibroAgregarAdmin entity) {
        if (entity == null)
            return false;

        Libro nuevo = new Libro(entity.titulo(), entity.autor(), entity.precio(), entity.imaUrl(), entity.sinopsis(),
                entity.disponibles());
        repositorioLibros.save(nuevo);

        return true;
    }

    public List<LibroDTO> libroAleatorio() {
        List<Libro> recomendado = repositorioLibros.findByRandomLibro();

        if (recomendado.isEmpty() || recomendado == null) {
            return null;
        }
        List<LibroDTO> librosfrontend = new ArrayList<>();
        recomendado.forEach(lib -> {
            System.out.println("Libro enviado a la petición: " + lib);
            // por cada libro que este contenido en libDispon
            librosfrontend.add(new LibroDTO(lib.getIdLibro(), lib.getnomLib(), lib.getAutorLibro(), lib.getPrecio(),
                    lib.getImagen(), lib.getSinopsis(), lib.getDisponibles()));
        });

        return librosfrontend;
    }
}
