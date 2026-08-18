package com.example.catalogo.dato;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.catalogo.servicio.entidades.Libro;

public interface repositorioLibros extends JpaRepository<Libro, Long>{
    
}
