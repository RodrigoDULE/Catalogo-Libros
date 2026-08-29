package com.example.catalogo.dtos;

public record UsuarioCarritoDTO(
    String nombreLibro,
    Long id,
    String titulo,
    String autor,
    double precio,
    String imaUrl,
    int disponibles,
    double subtotal,
    double total
    
) {
}
