package com.example.catalogo.dato;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.UsuarioCarrito;

public interface RepositorioUsuarioCarrito extends JpaRepository<UsuarioCarrito, Long> {
    UsuarioCarrito findByCarritoInterIdCarritoAndLibroInterIdLibro(Long idCarrito, Long idLibro);
    Page<UsuarioCarrito> findByCarritoInterIdCarrito(long Carrito, Pageable configuracion);
}
