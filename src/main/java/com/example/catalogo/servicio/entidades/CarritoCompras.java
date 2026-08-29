package com.example.catalogo.servicio.entidades;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Carrito_compras")
public class CarritoCompras {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idCarrito;

    @Column(name = "Total_Pagar")
    private double totalPagar;

    @Column(name = "Catidad_libros")
    private int cantidadTotalLibros;

    @OneToMany
    private List<UsuarioCarrito> intermedia = new ArrayList<>();

    public CarritoCompras() {
    }

    public CarritoCompras(double totalPagar, int cantidadTotalLibros) {
        this.totalPagar = totalPagar;
        this.cantidadTotalLibros = cantidadTotalLibros;
    }

    public long getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(long idCarrito) {
        this.idCarrito = idCarrito;
    }

    public double getTotalPagar() {
        return totalPagar;
    }

    public void setTotalPagar(double totalPagar) {
        this.totalPagar = totalPagar;
    }

    public int getCantidadTotalLibros() {
        return cantidadTotalLibros;
    }

    public void setCantidadTotalLibros(int cantidadTotalLibros) {
        this.cantidadTotalLibros = cantidadTotalLibros;
    }

    public List<UsuarioCarrito> getUsuarioCarritos() {
        return intermedia;
    }

    public void setUsuarioCarrito(UsuarioCarrito cantidadTotalLibros) {
        this.intermedia.add(cantidadTotalLibros);
    }

    public void estaDentroCarrito(Libro libro) {
        if (intermedia.contains(libro)) {
            System.out.println("Esta dentro de intermedia");
        }

        System.out.println("No esta dentro de intermedia");
    }
}
