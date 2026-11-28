package com.example.catalogo.servicio;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.catalogo.dato.RepositorioCarritoCompras;
import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dato.RepositorioUsuarioCarrito;
import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.dtos.CarritoComprasDTO;
import com.example.catalogo.dtos.UsuarioCarritoDTO;
import com.example.catalogo.servicio.entidades.CarritoCompras;
import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.Usuario;
import com.example.catalogo.servicio.entidades.UsuarioCarrito;

@Service
public class ServicioCarritoCompras {
    private final RepositorioCarritoCompras repositorioCarritoCompras;
    private final RepositorioUsuario repositorioUsuario;
    //private final RepositorioUsuarioCarrito repositorioUsuarioCarrito;
    private final repositorioLibros repositorioLibros;

    public ServicioCarritoCompras(RepositorioCarritoCompras repositorioCarritoCompras,
            RepositorioUsuario repositorioUsuario,
            RepositorioUsuarioCarrito repositorioUsuarioCarrito,
            repositorioLibros repositorioLibros) {
        this.repositorioCarritoCompras = repositorioCarritoCompras;
        this.repositorioUsuario = repositorioUsuario;
        //this.repositorioUsuarioCarrito = repositorioUsuarioCarrito;
        this.repositorioLibros = repositorioLibros;
    }

    public boolean agregaItemCarrito(CarritoComprasDTO itemCarrito) {
        // recuperamos al usuario, recuperamos el libro
        Usuario user = repositorioUsuario.findByauth0ID(itemCarrito.idUsuario());
        //Optional es como una caja, puede o no contener datos dentro de ella, en este caso, si contiene el dato se guarda dentro de la variable usuario,
        //.orElse hace que se guarde un valor nulo si no contiene nada dentro, la IA me recomendaba usar .orElseThrow pero eso unicamente lanza la esception,
        //Y no pasa dentro de las condiciones como if(user == null) porque nunca la variable tomara null como valor 
        
        Libro libro = repositorioLibros.findByIdLibro(itemCarrito.idLibro());
        CarritoCompras carrito = user.getCarritoCompra();

        // verificamos la cantidad disponible dentro del stock
        if (libro.getDisponibles() < 1 || libro.getDisponibles() < itemCarrito.cantidadxUnidad()) {
            return false;
        }

        // verificamos que el usuario tenga carrito
        if (carrito == null) {
            System.out.println("Usuario no tiene carrito, creando...");
            carrito = new CarritoCompras();
            UsuarioCarrito intermedia = new UsuarioCarrito();

            user.setCarritoCompra(carrito);
            carrito.setCantidadTotalLibros(1);
            intermedia.setCatidadxUnidad(itemCarrito.cantidadxUnidad());
            intermedia.setPrecioXUnidad(libro.getPrecio());
            intermedia.setSubtotal(itemCarrito.cantidadxUnidad(), libro.getPrecio());
            intermedia.setcarritoInter(carrito);
            intermedia.setlibroInter(libro);

            carrito.setUsuarioCarrito(intermedia);

            repositorioCarritoCompras.save(carrito);
            repositorioUsuario.save(user);
            //repositorioUsuarioCarrito.save(intermedia);

            return true;
        }

        if (carrito.estaDentroCarrito(libro)) {
            System.out.println("El libro ya existe dentro del carrito");
            return false;
        }

        // si no existe el libro dentro del carrito hacemos lo siguiente
        carrito.setCantidadTotalLibros(1);
        UsuarioCarrito intermedia = new UsuarioCarrito();

        user.setCarritoCompra(carrito);
        intermedia.setCatidadxUnidad(itemCarrito.cantidadxUnidad());
        intermedia.setPrecioXUnidad(libro.getPrecio());
        intermedia.setSubtotal(itemCarrito.cantidadxUnidad(), libro.getPrecio());
        intermedia.setcarritoInter(carrito);
        intermedia.setlibroInter(libro);

        carrito.setUsuarioCarrito(intermedia);

        repositorioCarritoCompras.save(carrito);
        repositorioUsuario.save(user);
        //repositorioUsuarioCarrito.save(intermedia);

        return true;
    }

    public List<UsuarioCarritoDTO> recuperaItemCarrito(String AuthoID, int pagina, int size) {
        // recuperamos al usuario
        Usuario user = repositorioUsuario.findByauth0ID(AuthoID);

        CarritoCompras car = user.getCarritoCompra();
        List<UsuarioCarrito> intermedia = car.getUsuarioCarritos();
        List<UsuarioCarritoDTO> paginaFront = intermedia.stream().map(lib -> {
            return new UsuarioCarritoDTO(lib.getlibroInter().getIdLibro(),
                    lib.getlibroInter().getnomLib(),
                    lib.getlibroInter().getAutorLibro(),
                    lib.getlibroInter().getPrecio(),
                    lib.getlibroInter().getImagen(),
                    lib.getlibroInter().getDisponibles(),
                    lib.getCatidadxUnidad(),
                    lib.getSubtotal());
        }).toList();
        System.out.println("Mando el retorno al front");
        return paginaFront;
    }

    public boolean borraItemCarrito(String Auth0ID, long idLibro) {
        // recuperamos al usuario y el libro que queremos borrar del carrito
        Usuario user = repositorioUsuario.findByauth0ID(Auth0ID);
        Libro libro = repositorioLibros.findByIdLibro(idLibro);
        CarritoCompras car = user.getCarritoCompra();

        if (car.borrarLibro(libro)) {
            //el cambio debe ser guardado dentro de la tabla intermedia, por lo tanto usamos casacadeAll
            //este cambio se hizo en las entidades 
            repositorioCarritoCompras.save(car);
            return true;
        }

        return false;
    }

}
