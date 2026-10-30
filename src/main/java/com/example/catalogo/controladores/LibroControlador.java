package com.example.catalogo.controladores;

import java.util.List;

import org.springframework.data.domain.Page;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalogo.dtos.LibroAgregarAdmin;
import com.example.catalogo.dtos.LibroDTO;
import com.example.catalogo.servicio.ServicioLibro;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController // regresa unicamente formato JSON
@RequestMapping("/api/controladorLibros")
@CrossOrigin(origins = "http://localhost:5173") // para que el localhost del front pueda hacer peticiones al back
public class LibroControlador {

    // inyectamos las dependencias
    private final ServicioLibro servicioLibro;

    // si la clase unicamente tiene un solo contructor es redundante poner el
    // autowired, ya que springboot lo hace por si solo
    // @Autowired
    public LibroControlador(ServicioLibro servicioLibro) {
        this.servicioLibro = servicioLibro;
    }

    @GetMapping("/api/publica/todos")
    public Page<LibroDTO> obtenerLibros(@RequestParam int numeroPagina, @RequestParam int numeroLibros) {

        System.out.println("numero pagina: " + numeroPagina);
        System.out.println("numero de libros: " + numeroLibros);

        Page<LibroDTO> libDispon = servicioLibro.librosDisponibles(numeroPagina, numeroLibros);

        return libDispon;

    }

    @GetMapping("/api/publica/buscar")
    public List<LibroDTO> obtenerLibrosporCriterio(@RequestParam("criterio") String criterio) {
        System.out.println("Criterio: " + criterio + " recibido.");
        List<LibroDTO> libDispon = servicioLibro.encuentraPorCriterio(criterio);

        return libDispon;
    }

    @GetMapping("/api/publica/seleccionado")
    public LibroDTO obtenerDetallesLibro(@RequestParam("idLibro") String id) {
        return servicioLibro.encuentraDetallesLibro(Long.parseLong(id));
    }

    @GetMapping("/api/publica/filtroxautor")
    public Page<LibroDTO> obtenerFiltroxAutor(@RequestParam String nombreAutor, @RequestParam int cantidadLibros) {
        return servicioLibro.recuperaLibrosAutor(nombreAutor, cantidadLibros);
    }

    @PostMapping("/agregarLibroAdmin")
    public boolean postMethodName(@RequestBody LibroAgregarAdmin entity) {
        System.out.println("Entidad Recibida del front" + entity);
        return servicioLibro.agregaLibroAdmin(entity);
    }

    /*
     * Habia un error, el cual no dejaba insertar un nuevo libro, el error era
     * ocasionado porque la BD generaba id ya usados dentro de la misma
     * asi que la IA propuso
     * SELECT setval(
     * pg_get_serial_sequence('libros', 'id_libro'),
     * COALESCE((SELECT MAX(id_libro) FROM libros), 0) + 1,
     * false
     * );
     * Eso nos ayuda a calcular el ultimo id ya existente dentro de la bd, le suma 1
     * y actualiza la secuencia para que el procimo libro use es id
     * EJEMPLO: si id = 5, configura el ultimo postgresql para que el id valido sea
     * 6
     */

}
