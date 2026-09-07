package com.example.catalogo.serviciotest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.catalogo.dato.RepositorioCarritoCompras;
import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dato.RepositorioUsuarioCarrito;
import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.dtos.CarritoComprasDTO;
import com.example.catalogo.dtos.UsuarioCarritoDTO;
import com.example.catalogo.servicio.ServicioCarritoCompras;
import com.example.catalogo.servicio.entidades.CarritoCompras;
import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.Usuario;
import com.example.catalogo.servicio.entidades.UsuarioCarrito;

@ExtendWith(MockitoExtension.class)
public class ServicioCarritoComprasTest {

    @Mock
    private RepositorioCarritoCompras repositorioCarritoCompras;
    @Mock
    private RepositorioUsuario repositorioUsuario;
    @Mock
    private RepositorioUsuarioCarrito repositorioUsuarioCarrito;
    @Mock
    private repositorioLibros repositorioLibros;

    @InjectMocks
    private ServicioCarritoCompras servicioCarritoCompras;

    @Test
    void agregaItemCarritoTest() {
        CarritoComprasDTO prueba = new CarritoComprasDTO("1", 1, 10, 10);
        Usuario user = new Usuario("null", " null", " null", " null");
        Libro lib = new Libro("null", " null", 0, " null", "null", 15);

        when(repositorioUsuario.findByauth0ID(prueba.idUsuario())).thenReturn(user);
        when(repositorioLibros.findByIdLibro(prueba.idLibro())).thenReturn(lib);

        boolean esta = servicioCarritoCompras.agregaItemCarrito(prueba);

        assertTrue(esta);

    }

    @Test
    void agregarItemYaDentro() {
        CarritoComprasDTO prueba = new CarritoComprasDTO("1", 1, 10, 10);
        Usuario user = new Usuario("null", " null", " null", " null");
        Libro lib = new Libro("null", " null", 0, " null", "null", 15);
        lib.setIdLibro(1L); //necesario para que java puedaa lanzar la comparacion y que no apunte a objetos nulos

        //agregamos item al carrito
        CarritoCompras car = new CarritoCompras();
        UsuarioCarrito intermeCarrito = new UsuarioCarrito();
        intermeCarrito.setlibroInter(lib);
        car.setUsuarioCarrito(intermeCarrito);
        user.setCarritoCompra(car);

        when(repositorioUsuario.findByauth0ID(prueba.idUsuario())).thenReturn(user);
        when(repositorioLibros.findByIdLibro(1L)).thenReturn(lib);

        boolean esta = servicioCarritoCompras.agregaItemCarrito(prueba);

        assertFalse(esta);

    }

    @Test 
    void agregarItemCarritoExistente(){
        CarritoComprasDTO prueba = new CarritoComprasDTO("1", 1, 10, 10);
        Usuario user = new Usuario("null", " null", " null", " null");
        Libro lib = new Libro("null", " null", 0, " null", "null", 15);
        lib.setIdLibro(1L); //necesario para que java puedaa lanzar la comparacion y que no apunte a objetos nulos

        //agregamos item al carrito
        CarritoCompras car = new CarritoCompras();
        user.setCarritoCompra(car);

        when(repositorioUsuario.findByauth0ID(prueba.idUsuario())).thenReturn(user);
        when(repositorioLibros.findByIdLibro(1L)).thenReturn(lib);

        boolean esta = servicioCarritoCompras.agregaItemCarrito(prueba);

        assertTrue(esta);

    }

    @Test
    void recuperaItemCarrito(){
        String idUsuario= "1";
        int pagina = 0;
        int size = 10;
        
        //Necesito aisla el acceso a la BD , creo usuario, y hacemos la simulacion del que el usuario existte dentro de la BD
        Usuario user = new Usuario("idUsuario", "idUsuario", "idUsuario", "idUsuario");
        Libro lib = new Libro();
        Libro lib2 = new Libro();
        //Le metemos una lista de intermedias alusuario para que pueda retornar algo ya lleno
        UsuarioCarrito serCar = new UsuarioCarrito();
        serCar.setlibroInter(lib);
        UsuarioCarrito serCar2 = new UsuarioCarrito();
        serCar2.setlibroInter(lib2);
        CarritoCompras car = new CarritoCompras();
        
        user.setCarritoCompra(car);
        car.setUsuarioCarrito(serCar);
        car.setUsuarioCarrito(serCar2);

        when(repositorioUsuario.findByauth0ID("1")).thenReturn(user);
    
        List<UsuarioCarritoDTO> retorno = servicioCarritoCompras.recuperaItemCarrito(idUsuario, pagina, size);

        assertEquals(2, retorno.size());

        //Basicamente lo que se tiene que hacer es simular tooodo el escenario que necesita el metodo, en este caso
        //Se necesita que el usaurio existente tenga un carriito, dentro de este carrito se necesita una tabla intermedia que contenga 
        //libros, es decir simulo todo el escenario que el metodo probara, es decir si hago algo como la llamada a dos repositorio, eso lo tengo que simular con mockio
        
    } 
}
