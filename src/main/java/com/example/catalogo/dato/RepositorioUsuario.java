package com.example.catalogo.dato;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.catalogo.servicio.entidades.Usuario;

public interface RepositorioUsuario extends JpaRepository<Usuario, Long>{
    Usuario findByauth0ID(String identificadoAuth);
}
