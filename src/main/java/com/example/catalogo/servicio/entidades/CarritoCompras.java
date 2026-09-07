package com.example.catalogo.servicio.entidades;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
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

    @OneToMany(mappedBy = "carritoInter", cascade = CascadeType.ALL, orphanRemoval = true) // mapeara la clase de la
                                                                                           // tabla intermedia, la cual
                                                                                           // usara como tabla
                                                                                           // intermedia y evitara crear
                                                                                           // tablas de mas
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
        this.cantidadTotalLibros += cantidadTotalLibros;
    }

    public List<UsuarioCarrito> getUsuarioCarritos() {
        return intermedia;
    }

    public void setUsuarioCarrito(UsuarioCarrito cantidadTotalLibros) {
        this.intermedia.add(cantidadTotalLibros);
    }

    public boolean estaDentroCarrito(Libro libro) {
        return intermedia.stream().anyMatch(item -> item.getlibroInter().getIdLibro().equals(libro.getIdLibro()));
    }

    public boolean borrarLibro(Libro libro) {
        return intermedia.removeIf(item -> item.getlibroInter().getIdLibro().equals(libro.getIdLibro()));
    }
}
