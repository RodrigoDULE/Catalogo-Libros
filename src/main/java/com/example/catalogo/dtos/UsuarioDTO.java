package com.example.catalogo.dtos;

public record UsuarioDTO(
    String auth0ID,
    String nombreUsuario,
    String correoElectronico,
    String rolUsuario
){}
