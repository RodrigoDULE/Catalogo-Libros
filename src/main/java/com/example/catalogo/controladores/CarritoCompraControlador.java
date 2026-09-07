package com.example.catalogo.controladores;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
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



@RestController 
@RequestMapping("/api/carritoCompra")
@CrossOrigin(origins = "http://localhost:5173")
public class CarritoCompraControlador {

    private final ServicioCarritoCompras servicioCarritoCompras;

    CarritoCompraControlador(ServicioCarritoCompras servicioCarritoCompras){
        this.servicioCarritoCompras = servicioCarritoCompras;
    }

    @PostMapping("agregaCarrito")
    public boolean agregaLibroCarrito(@RequestBody CarritoComprasDTO entity) {
        
        return servicioCarritoCompras.agregaItemCarrito(entity);
    }
    
    @GetMapping("/recuperaLibros")
    public List<UsuarioCarritoDTO> recuperaLibrosCarrito(@RequestParam String Auth0ID, @RequestParam int pagina, @RequestParam int size) {
        return servicioCarritoCompras.recuperaItemCarrito(Auth0ID, pagina, size);
    }

    @DeleteMapping("/borraLibroCarrito")
    public boolean eliminaLibroCarrito(@RequestParam String Auth0ID, @RequestParam long idLibro){
        return servicioCarritoCompras.borraItemCarrito(Auth0ID, idLibro);
    }
    
}
