package com.example.catalogo.servicio.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "IntermediaCarritoProd")
public class UsuarioCarrito {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idIntermedia;

    @ManyToOne
    //@Column(name = "carritoInter", nullable = false)
    private CarritoCompras carritoInter;

    @ManyToOne
    //@Column(name = "libroInter", nullable = false)
    private Libro libroInter;

    @Column(name = "catidadxUnidad", nullable = false)
    private int catidadxUnidad;

    @Column(name = "subtotal")
    private double subtotal;

    @Column(name = "precioxUnidad")
    private double precioxUnidad;

    public UsuarioCarrito() {
    }

    public UsuarioCarrito(CarritoCompras carritoInter, Libro libroInter, int catidadxUnidad, double subtotal, double precioxUnidad) {
        this.carritoInter = carritoInter;
        this.libroInter = libroInter;
        this.catidadxUnidad = catidadxUnidad;
        this.subtotal=subtotal;
        this.precioxUnidad = precioxUnidad;
    }

    public long getIdIntermedia() {
        return idIntermedia;
    }

    public void setIdIntermedia(long idIntermedia) {
        this.idIntermedia = idIntermedia;
    }

    public CarritoCompras getcarritoInter() {
        return carritoInter;
    }

    public void setcarritoInter(CarritoCompras carritoInter) {
        this.carritoInter = carritoInter;
    }

    public Libro getlibroInter() {
        return libroInter;
    }

    public void setlibroInter(Libro libroInter) {
        this.libroInter = libroInter;
    }

    public int getCatidadxUnidad() {
        return catidadxUnidad;
    }

    public void setCatidadxUnidad(int catidadxUnidad) {
        this.catidadxUnidad = catidadxUnidad;
    }

    public double getSubtotal(){
        return subtotal;
    }

    //este total se va a calcular por producto
    public void setSubtotal(int cantidadxUnida, double precio){
        this.subtotal = cantidadxUnida * precio;
    }

    public double getPrecioXUnidad(){
        return precioxUnidad;
    }

    public void setPrecioXUnidad(double precioxUnidad){
        this.precioxUnidad = precioxUnidad;
    }

}
