package com.example.catalogo.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.catalogo.dtos.FavoritoDTO;
import com.example.catalogo.dtos.LibroDTO;
import com.example.catalogo.servicio.ServicioFavorito;

@RestController
@RequestMapping("/agregarfavorito")
@CrossOrigin(origins = "http://localhost:5173")
public class FavoritoControlador {

    private final ServicioFavorito servicioFavorito;

    public FavoritoControlador(ServicioFavorito servicioFavorito) {
        this.servicioFavorito = servicioFavorito;
    }

    @PostMapping("/libfav")
    public boolean agregarLibroFavorito(@RequestBody FavoritoDTO entity) {

        System.out.println("Dato recibido: " + entity.idLibroAgregar());
        System.out.println("Dato recibido: " + entity.auth0ID());

        return servicioFavorito.agregaLibroFavorito(entity);
    }

    @GetMapping("/recupera")
    public List<LibroDTO> recuperaFavoritos(@RequestParam("auth0ID") String cliente) {
        // TODO: process POST request
        System.out.println("Email del cliente: " + cliente);
        return servicioFavorito.recuperaFavoritos(cliente);
    }

    @DeleteMapping("/eliminarLibro")
    public boolean eliminarLibroFavorito(@RequestParam String auth0ID, @RequestParam String idLibroAgregar) {
        System.out.println("Eliminar: " + auth0ID );
        System.out.println("Eliminar: " + idLibroAgregar );
        return servicioFavorito.borrarFavorito(auth0ID, idLibroAgregar);
    }

}
