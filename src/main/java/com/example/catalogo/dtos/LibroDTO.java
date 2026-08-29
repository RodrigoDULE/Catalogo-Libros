package com.example.catalogo.dtos;

public record LibroDTO(
    Long id,
    String titulo,
    String autor,
    double precio,
    String imaUrl,
    String sinopsis,
    int disponibles
) {}
