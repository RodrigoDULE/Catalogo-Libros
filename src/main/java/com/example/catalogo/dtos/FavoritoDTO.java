package com.example.catalogo.dtos;

public record FavoritoDTO(
    String idLibroAgregar, //id del libro que se desea agregar a favoritos
    String auth0ID //id del cliente que desea agregar libros a sus favoritos
) {} 
    
