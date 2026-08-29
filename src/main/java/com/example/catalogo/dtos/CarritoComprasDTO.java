package com.example.catalogo.dtos;

public record CarritoComprasDTO(
    String idUsuario,
    long idLibro,
    int cantidadxUnidad,
    double precioXUnidad
) {
} 
    

