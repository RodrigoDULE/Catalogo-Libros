package com.example.catalogo.servicio.entidades;

public record LibroDTO(
    Long id,
    String titulo,
    String autor,
    double precio,
    String imaUrl,
    String sinopsis
) {}
