package com.example.catalogo.controladores;

import java.util.List;

import org.springframework.data.domain.Page;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalogo.dtos.LibroDTO;
import com.example.catalogo.servicio.ServicioLibro;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController //regresa unicamente formato JSON 
@RequestMapping("/api/controladorLibros")
@CrossOrigin(origins = "http://localhost:5173") //para que el localhost del front pueda hacer peticiones al back
public class LibroControlador {
    
    //inyectamos las dependencias
    private final ServicioLibro servicioLibro;

    //si la clase unicamente tiene un solo contructor es redundante poner el autowired, ya que springboot lo hace por si solo
   // @Autowired
    public LibroControlador(ServicioLibro servicioLibro){
        this.servicioLibro= servicioLibro;
    }

    @GetMapping
    public Page<LibroDTO> obtenerLibros(@RequestParam int numeroPagina, @RequestParam int numeroLibros){

        System.out.println("numero pagina: " + numeroPagina);
        System.out.println("numero de libros: "+ numeroLibros);

        Page<LibroDTO> libDispon = servicioLibro.librosDisponibles(numeroPagina, numeroLibros);

        return libDispon;

    }

     
    @GetMapping("/buscar")
    public List<LibroDTO> obtenerLibrosporCriterio(@RequestParam("criterio") String criterio){
        System.out.println("Criterio: " + criterio + " recibido.");
        List<LibroDTO> libDispon = servicioLibro.encuentraPorCriterio(criterio);

        return libDispon;
    }

    @GetMapping("/seleccionado")
    public LibroDTO obtenerDetallesLibro(@RequestParam("idLibro") String id) {
        return servicioLibro.encuentraDetallesLibro(Long.parseLong(id));
    }

    @GetMapping("/filtroxautor")
    public Page<LibroDTO> obtenerFiltroxAutor(@RequestParam String nombreAutor, @RequestParam int cantidadLibros) {
        return servicioLibro.recuperaLibrosAutor(nombreAutor, cantidadLibros);
    }
    
    @PostMapping("/agregarLibroAdmin")
    public boolean postMethodName(@RequestBody LibroDTO entity) {
        return servicioLibro.agregaLibroAdmin(entity);
    }
    
    
}
