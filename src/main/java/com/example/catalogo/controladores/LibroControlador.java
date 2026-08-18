package com.example.catalogo.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalogo.servicio.ServicioLibro;
import com.example.catalogo.servicio.entidades.Libro;

@RestController //regresa unicamente formato JSON 
@RequestMapping("/api/controladorLibros")
@CrossOrigin(origins = "http://localhost:5173") //para que el localhost del front pueda hacer peticiones al back
public class LibroControlador {
    
    //inyectamos las dependencias
    private final ServicioLibro servicioLibro;

    //si la clase unicamente tiene un solo contructor es redundante poner el autowired, ya que springboot lo hace por si solo
    @Autowired
    public LibroControlador(ServicioLibro servicioLibro){
        this.servicioLibro= servicioLibro;
    }

    @GetMapping
    public List<Libro> obtenerLibros(){
        System.out.println("Peticion recibida");
        List<Libro> libDispon = servicioLibro.librosDisponibles();

        libDispon.forEach(lib -> System.out.println("Libro enviado a la petición: " + lib));

        return libDispon;

    }
}
