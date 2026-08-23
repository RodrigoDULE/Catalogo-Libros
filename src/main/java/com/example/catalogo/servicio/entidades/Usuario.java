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

    @Column(name="nombre_Usuario", nullable = false)
    private String nombreUsuario;
    
    @Column(name= "correo_Usuario", nullable = false, unique = true)
    private String correoElectronico;

    @Column(name = "rolUsuario", nullable = false)
    private String rolUsuario;

    @OneToOne
    private Favorito favorito;

    public Usuario() {
    }

    public Usuario(String nombreUsuario, String correoElectronico, String rolUsuario) {
        this.nombreUsuario = nombreUsuario;
        this.correoElectronico = correoElectronico;
        this.rolUsuario = rolUsuario;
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

    
}
