package com.example.catalogo.dato;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.catalogo.servicio.entidades.Favorito;


public interface RepositorioFavorito extends JpaRepository<Favorito, Long>{
    Favorito findByIdFavorito(long idFavorito);
}
