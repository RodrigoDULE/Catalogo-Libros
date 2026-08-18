package com.example.catalogo.servicio.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLibro;

    @Column(name = "titulo_Libro", nullable = false, length = 50, unique = true)
    private String nombreLibro;

    @Column(name = "autor_libro", length = 50)
    private String autorLibro;

    @Column(name = "precio", nullable = false)
    private double precio;

    @Column(name = "url_imagen")
    private String imagen;

    // 1. Constructor vacío obligatorio para JPA
    public Libro() {
    }

    // 2. Constructor con parámetros (No incluimos idLibro porque se autogenera)
    public Libro(String nombreLibro, String autorLibro, double precio, String imagen) {
        this.nombreLibro = nombreLibro;
        this.autorLibro = autorLibro;
        this.precio = precio;
        this.imagen = imagen;
    }

    // 3. Getters y Setters
    public Long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }

    public String getNombreLibro() {
        return nombreLibro;
    }

    public void setNombreLibro(String nombreLibro) {
        this.nombreLibro = nombreLibro;
    }

    public String getAutorLibro() {
        return autorLibro;
    }

    public void setAutorLibro(String autorLibro) {
        this.autorLibro = autorLibro;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}