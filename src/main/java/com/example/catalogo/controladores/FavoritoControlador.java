package com.example.catalogo.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<Boolean> agregarLibroFavorito(@RequestBody FavoritoDTO entity) {

        System.out.println("Dato recibido: " + entity.idLibroAgregar());
        System.out.println("Dato recibido: " + entity.auth0ID());

        boolean esta = servicioFavorito.agregaLibroFavorito(entity);

        if (esta) {
            return ResponseEntity.status(HttpStatus.OK).body(esta);
        }

        return ResponseEntity.status(HttpStatus.CONFLICT).body(esta);
    }

    @GetMapping("/recupera")
    public ResponseEntity<List<LibroDTO>> recuperaFavoritos(@RequestParam("auth0ID") String cliente) {
        System.out.println("Email del cliente: " + cliente);
        List<LibroDTO> response = servicioFavorito.recuperaFavoritos(cliente);

        if (response != null) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

    }

    @DeleteMapping("/eliminarLibro")
    public ResponseEntity<Boolean> eliminarLibroFavorito(@RequestParam String auth0ID, @RequestParam String idLibroAgregar) {
        System.out.println("Eliminar: " + auth0ID);
        System.out.println("Eliminar: " + idLibroAgregar);
        boolean response  = servicioFavorito.borrarFavorito(auth0ID, idLibroAgregar);

        if(response){
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }

            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

}
