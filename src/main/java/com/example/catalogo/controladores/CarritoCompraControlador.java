package com.example.catalogo.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalogo.dtos.CarritoComprasDTO;
import com.example.catalogo.dtos.UsuarioCarritoDTO;
import com.example.catalogo.servicio.ServicioCarritoCompras;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/carritoCompra")
@CrossOrigin(origins = "http://localhost:5173")
public class CarritoCompraControlador {

    private final ServicioCarritoCompras servicioCarritoCompras;

    CarritoCompraControlador(ServicioCarritoCompras servicioCarritoCompras) {
        this.servicioCarritoCompras = servicioCarritoCompras;
    }

    @PostMapping("agregaCarrito")
    public ResponseEntity<Boolean> agregaLibroCarrito(@RequestBody CarritoComprasDTO entity) {

        boolean response = servicioCarritoCompras.agregaItemCarrito(entity);

        if (response) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @GetMapping("/recuperaLibros")
    public ResponseEntity<List<UsuarioCarritoDTO>> recuperaLibrosCarrito(@RequestParam String Auth0ID,
            @RequestParam int pagina,
            @RequestParam int size) {
        List<UsuarioCarritoDTO> usuario = servicioCarritoCompras.recuperaItemCarrito(Auth0ID, pagina, size);
        if (usuario != null) {
            return ResponseEntity.status(HttpStatus.OK).body(usuario);
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(usuario);

    }

    @DeleteMapping("/borraLibroCarrito")
    public ResponseEntity<Boolean> eliminaLibroCarrito(@RequestParam String Auth0ID, @RequestParam long idLibro) {
        boolean response = servicioCarritoCompras.borraItemCarrito(Auth0ID, idLibro);

        if (response) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response); 
    }

}
