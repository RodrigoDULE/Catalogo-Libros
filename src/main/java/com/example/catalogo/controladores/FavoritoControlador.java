package com.example.catalogo.controladores;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalogo.servicio.entidades.FavoritoDTO;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.catalogo.servicio.ServicioFavorito;


@RestController
@RequestMapping("/agregarfavorito")
@CrossOrigin(origins = "http://localhost:5173")
public class FavoritoControlador {
    
    private final ServicioFavorito servicioFavorito;
 
    public FavoritoControlador(ServicioFavorito servicioFavorito){
        this.servicioFavorito = servicioFavorito;
    } 
 
    @PostMapping("/libfav")
    public boolean agregarLibroFavorito(@RequestBody FavoritoDTO entity) {
        
        System.out.println("Dato recibido: " + entity.idLibroAgregar());
        System.out.println("Dato recibido: " + entity.emailCliente());


        return servicioFavorito.agregaLibroFavorito(entity);
    }
    
}
