package com.example.catalogo.servicio.entidades;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Favoritos")
public class Favorito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idFavorito;

    @Column(name= "total_libros", nullable = false)
    private int total_libros;
    
    @ManyToMany
    private List<Libro> libros = new ArrayList<>();

    public Favorito() {
    }

    // Constructor con parámetros
    public Favorito(int total_libros, List<Libro> libros) {
        this.total_libros = total_libros;
        this.libros = libros;
    }

    public long getIdFavorito() {
        return idFavorito;
    }

    public void setIdFavorito(long idFavorito) {
        this.idFavorito = idFavorito;
    }

    public int getTotal_libros() {
        return total_libros;
    }

    //Solo se puede agregar/borrar un libro a la vez
    public void setTotal_libros(int total_libros) {
        this.total_libros += total_libros;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(Libro libros) {
        this.libros.add(libros);
    }

    public boolean existeDentro(Libro libroFav){
        return libros.contains(libroFav);
    }

    public boolean eliminaLibro(Libro libro){
        boolean borrado = libros.remove(libro);
        if(borrado){
            setTotal_libros(-1);
            return true;
        }

        return false;
    }
}
