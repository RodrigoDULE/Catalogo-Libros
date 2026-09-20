package com.example.catalogo.dtos;

public record LibroAgregarAdmin (
    String titulo,
    String autor,
    double precio,
    String imaUrl,
    String sinopsis,
    int disponibles
){
    
}
