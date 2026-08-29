package com.example.catalogo.dato;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.catalogo.servicio.entidades.CarritoCompras;

public interface RepositorioCarritoCompras extends JpaRepository<CarritoCompras, Long>{
    
}
