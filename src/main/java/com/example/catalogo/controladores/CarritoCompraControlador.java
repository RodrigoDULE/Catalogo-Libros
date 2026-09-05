package com.example.catalogo.controladores;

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



@RestController //es que va reenviar los datos por formato JSON
@RequestMapping("/api/carritoCompra")
@CrossOrigin(origins = "http://localhost:5173")
public class CarritoCompraControlador {

    private final ServicioCarritoCompras servicioCarritoCompras;

    public CarritoCompraControlador( ServicioCarritoCompras servicioCarritoCompras){
        this.servicioCarritoCompras=servicioCarritoCompras;
    }

    @PostMapping("/agregaCarrito")
    public boolean agregarProdCarrito(@RequestBody CarritoComprasDTO entity) {
        System.out.println("Dato recibido del front: " + entity.idLibro());
        System.out.println("Dato recibido del front: " + entity.idUsuario());
        
        return servicioCarritoCompras.agregaLibroCarrito(entity);
    }
    
    @GetMapping("/recuperaCarrito")
    public Page<UsuarioCarritoDTO> recuperaCarrito(@RequestParam String Auth0ID, @RequestParam int pagina, @RequestParam int size) {
        System.out.println("El id que me pasaron es: " +  Auth0ID);

        return servicioCarritoCompras.recuperaLibrosCarrito(Auth0ID, pagina, size);
    }
    
    @DeleteMapping("/borraLibroCarrito")
    public boolean borraLibroCarrito(@RequestParam String Auth0ID, @RequestParam long idLibro){
        System.out.println("Peticion recibida: "+ Auth0ID);
        return servicioCarritoCompras.removerItemCarrito(Auth0ID, idLibro);
    }
}


