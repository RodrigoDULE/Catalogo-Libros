package com.example.catalogo.dtos;

public record UsuarioCarritoDTO(
    Long idLibro,
    String titulo,
    String autor,
    double precio,
    String imaUrl,
    int disponibles,
    int cantidadxUnidad,
    double subtotal
    
) {
}
