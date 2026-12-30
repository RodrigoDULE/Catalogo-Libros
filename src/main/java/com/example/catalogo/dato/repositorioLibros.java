package com.example.catalogo.dato;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.catalogo.servicio.entidades.Libro;
import java.util.List;


public interface repositorioLibros extends JpaRepository<Libro, Long>{
    Page<Libro> findByNomLibContainingIgnoreCase(String criterio, Pageable configuracion);
    Libro findByIdLibro(long idLibro);
    Page<Libro> findByAutorLibroContainingIgnoreCase(Pageable page, String autorLibro);
    @Query(value = "select * from libros order by RANDOM() limit 5", nativeQuery = true)
    List<Libro> findByRandomLibro();
}
