package com.example.catalogo.servicio.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idUsuario;

    
    @Column(name="auth0ID", nullable = false, unique = true)
    private String auth0ID;  //sirve si despues el usuario desa actualizar su emai u otra cosa y no se borren los datos que el mismo contiene

    @Column(name="nombre_Usuario", nullable = false)
    private String nombreUsuario;
    
    @Column(name= "correo_Usuario", nullable = false)
    private String correoElectronico;

    @Column(name = "rolUsuario", nullable = false)
    private String rolUsuario;

    @OneToOne
    private Favorito favorito;

    @OneToOne
    private CarritoCompras carrito;

    public Usuario() {
    }

    public Usuario(String nombreUsuario, String correoElectronico, String rolUsuario, String auth0ID) {
        this.nombreUsuario = nombreUsuario;
        this.correoElectronico = correoElectronico;
        this.rolUsuario = rolUsuario;
        this.auth0ID = auth0ID;
    }

    public CarritoCompras getCarritoCompra(){
        return carrito;
    }

    public void setCarritoCompra(CarritoCompras carrito){
        this.carrito = carrito;
    }

    public Favorito getFavorito(){
        return favorito;
    }

    public void setFavorito(Favorito favorito){
        this.favorito = favorito;
    }
    
    public long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getRolUsuario() {
        return rolUsuario;
    }

    public void setRolUsuario(String rolUsuario) {
        this.rolUsuario = rolUsuario;
    }

    public String getauth0id(){
        return auth0ID;
    }

    public void setauth0ID(String auth0ID){
        this.auth0ID = auth0ID;
    }

    
}
