package com.example.catalogo.controladores;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/libros")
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

    @GetMapping("/publica/todos")
    public ResponseEntity<Page<LibroDTO>> obtenerLibros(@RequestParam int numeroPagina,
            @RequestParam int numeroLibros) {

        System.out.println("numero pagina: " + numeroPagina);
        System.out.println("numero de libros: " + numeroLibros);

        if (numeroPagina < 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        Page<LibroDTO> libDispon = servicioLibro.librosDisponibles(numeroPagina, numeroLibros);

        if (libDispon.hasContent()) {
            return ResponseEntity.status(HttpStatus.OK).body(libDispon);
        }

        return ResponseEntity.status(HttpStatus.CONFLICT).body(null);

    }

    @GetMapping("/publica/buscar")
    public ResponseEntity<Page<LibroDTO>> obtenerLibrosporCriterio(@RequestParam("criterio") String criterio, @RequestParam("pagina") int pagina, @RequestParam("noLibros") int noLibros) {
        System.out.println("Criterio: " + criterio + " recibido.");

        if (criterio == "" || criterio == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        Page<LibroDTO> libDispon = servicioLibro.encuentraPorCriterio(criterio, pagina, noLibros);

        if (libDispon != null) {
            return ResponseEntity.status(HttpStatus.OK).body(libDispon);
        }


        return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
    }

    @GetMapping("/publica/seleccionado")
    public ResponseEntity<LibroDTO> obtenerDetallesLibro(@RequestParam("idLibro") String id) {

        if (id == "" || id == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        LibroDTO lib = servicioLibro.encuentraDetallesLibro(Long.parseLong(id));

        if (lib != null) {
            return ResponseEntity.status(HttpStatus.OK).body(lib);
        }

        return ResponseEntity.status(HttpStatus.CONFLICT).body(lib);
    }

    @GetMapping("/publica/filtroxautor")
    public ResponseEntity<Page<LibroDTO>> obtenerFiltroxAutor(@RequestParam String nombreAutor,
            @RequestParam int cantidadLibros) {
        if (nombreAutor == null || nombreAutor == "") {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        Page<LibroDTO> libDisponibles = servicioLibro.recuperaLibrosAutor(nombreAutor, cantidadLibros);

        if (libDisponibles != null) {
            return ResponseEntity.status(HttpStatus.OK).body(libDisponibles);

        }

        return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
    }

    @PostMapping("/agregarLibroAdmin")
    public ResponseEntity<Boolean> postMethodName(@RequestBody LibroAgregarAdmin entity) {
        System.out.println("Entidad Recibida del front" + entity);
        boolean bol = servicioLibro.agregaLibroAdmin(entity);

        if (bol) {
            return ResponseEntity.status(HttpStatus.OK).body(bol);
        }

        return ResponseEntity.status(HttpStatus.CONFLICT).body(bol);
    }

    @GetMapping("/publica/recomendado")
    public ResponseEntity<List<LibroDTO>> libroRecomendado() {
        List<LibroDTO> recomeDto = servicioLibro.libroAleatorio();
        if (recomeDto == null || recomeDto.isEmpty()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(recomeDto);
        }
        return ResponseEntity.status(HttpStatus.OK).body(recomeDto);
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
