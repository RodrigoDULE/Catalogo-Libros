package com.example.catalogo.dato;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.catalogo.servicio.entidades.Libro;
import java.util.List;


public interface repositorioLibros extends JpaRepository<Libro, Long>{
    List<Libro> findByNomLibContainingIgnoreCase(String criterio);
    Libro findByIdLibro(long idLibro);
    Page<Libro> findByAutorLibroContainingIgnoreCase(Pageable page, String autorLibro);
}
