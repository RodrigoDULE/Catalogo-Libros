package com.example.catalogo.servicio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
    private final repositorioLibros repositorioLibros;
    private final RepositorioUsuarioCarrito repositorioUsuarioCarrito;

    public ServicioCarritoCompras(RepositorioCarritoCompras repositorioCarritoCompras,
            RepositorioUsuario repositorioUsuario, repositorioLibros repositorioLibros,
            RepositorioUsuarioCarrito repositorioUsuarioCarrito) {
        this.repositorioCarritoCompras = repositorioCarritoCompras;
        this.repositorioUsuario = repositorioUsuario;
        this.repositorioLibros = repositorioLibros;
        this.repositorioUsuarioCarrito = repositorioUsuarioCarrito;
    }

    public boolean agregaLibroCarrito(CarritoComprasDTO entity) {
        // encontramos al usuario por su id Unico de auth0
        Usuario user = repositorioUsuario.findByauth0ID(entity.idUsuario());
        CarritoCompras carritoUsuario = user.getCarritoCompra();
        Libro libroAgregar = repositorioLibros.findByIdLibro(entity.idLibro());

        if (libroAgregar.getDisponibles() <= 0 || libroAgregar.getDisponibles() <= entity.cantidadxUnidad()) {
            return false;
        }

        if (carritoUsuario == null) {
            System.out.println("Creamos un nuevo carrito al usuario");
            CarritoCompras nuevoCarro = new CarritoCompras();
            UsuarioCarrito intermedia = new UsuarioCarrito();

            user.setCarritoCompra(nuevoCarro); // enlazamos el carrito con el propietario

            intermedia.setcarritoInter(nuevoCarro);
            intermedia.setlibroInter(libroAgregar);
            intermedia.setCatidadxUnidad(entity.cantidadxUnidad());
            intermedia.setPrecioXUnidad(entity.precioXUnidad());
            intermedia.setSubtotal(entity.cantidadxUnidad(), entity.precioXUnidad());

            repositorioCarritoCompras.save(nuevoCarro);
            repositorioUsuarioCarrito.save(intermedia);
            repositorioUsuario.save(user);

            return true;
        }

        // verificamos que este dentro del carrito
        System.out.println("Usuario ya tiene carrito");
        // puedo hacerlo de dos maneras, una es recuperando todods los productos
        // guardados dentro del carrito, es decir una lista de UsuarioCarrito que
        // contenga el Id del carrito
        // opcion dos: es recuperar el carrito que contiene el articulo en particular
        UsuarioCarrito estaDentro = repositorioUsuarioCarrito.findByCarritoInterIdCarritoAndLibroInterIdLibro(
                carritoUsuario.getIdCarrito(), libroAgregar.getIdLibro());

        if (estaDentro != null) {
            System.out.println("El producto esta dentro del carrito");
            return false;
        }

        UsuarioCarrito intermedia = new UsuarioCarrito();

        intermedia.setcarritoInter(carritoUsuario);
        intermedia.setlibroInter(libroAgregar);
        intermedia.setCatidadxUnidad(entity.cantidadxUnidad());
        intermedia.setPrecioXUnidad(entity.precioXUnidad());
        intermedia.setSubtotal(entity.cantidadxUnidad(), entity.precioXUnidad());

        repositorioUsuarioCarrito.save(intermedia);
        carritoUsuario.setUsuarioCarrito(intermedia); // solo es prueba

        repositorioCarritoCompras.save(carritoUsuario);

        return true;
    }

    public Page<UsuarioCarritoDTO> recuperaLibrosCarrito(String Auth0ID, int paginal, int size) {

        // recuperamos el usuario
        Usuario user = repositorioUsuario.findByauth0ID(Auth0ID);
        CarritoCompras car = user.getCarritoCompra();

        // recuperamos todos lo carritos de la tabla intermedia los cuales contendran el
        // id del carrito
        Pageable configuracion = PageRequest.of(paginal, size);
        Page<UsuarioCarrito> carritoUsuario = repositorioUsuarioCarrito.findByCarritoInterIdCarrito(car.getIdCarrito(),
                configuracion);

        /*
         * Page<Libro> disponibles = carritoUsuario.map(libro -> libro.getlibroInter());
         * 
         * Page<UsuarioCarritoDTO> librosfrontend = disponibles.map(lib -> {
         * System.out.println("Libro enviado a la petición: " + lib);
         * 
         * return new UsuarioCarritoDTO(
         * lib.getIdLibro(),
         * lib.getnomLib(),
         * lib.getAutorLibro(),
         * lib.getPrecio()
         * lib.getImagen(),
         * lib.getDisponibles(),
         * );
         * });
         */

        Page<UsuarioCarritoDTO> librosfrontend = carritoUsuario.map(item -> {
            return new UsuarioCarritoDTO(
                    item.getlibroInter().getIdLibro(),
                    item.getlibroInter().getnomLib(),
                    item.getlibroInter().getAutorLibro(),
                    item.getlibroInter().getPrecio(),
                    item.getlibroInter().getImagen(),
                    item.getlibroInter().getDisponibles(),
                    item.getCatidadxUnidad(),
                    item.getSubtotal());
        });

        // 4. Retornamos la nueva página
        return librosfrontend;
    }

    public boolean removerItemCarrito(String Auth0ID, long idLibro) {
        // recuperamos al usuario
        Usuario user = repositorioUsuario.findByauth0ID(Auth0ID);
        Libro lib = repositorioLibros.findByIdLibro(idLibro);
        CarritoCompras carrito = user.getCarritoCompra();

        if(carrito.borrarLibro(lib)){
            repositorioCarritoCompras.save(carrito);
            repositorioUsuarioCarrito.deleteByIdLibroInter(lib);
            return true;
        }

        return false;
    }
}
