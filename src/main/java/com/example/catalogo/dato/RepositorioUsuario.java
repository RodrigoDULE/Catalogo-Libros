package com.example.catalogo.dato;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.catalogo.servicio.entidades.Usuario;

public interface RepositorioUsuario extends JpaRepository<Usuario, Long>{
    Usuario findByCorreoElectronico(String correoElectronico);
}
