package com.example.catalogo.servicio;

import org.springframework.stereotype.Service;
import com.example.catalogo.dato.RepositorioFavorito;
import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.servicio.entidades.Favorito;
import com.example.catalogo.servicio.entidades.FavoritoDTO;
import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.Usuario;

@Service
public class ServicioFavorito {
    
    private RepositorioFavorito repositorioFavorito;
    private RepositorioUsuario repositorioUsuario;
    private repositorioLibros repositorioLibros;

    public ServicioFavorito(RepositorioFavorito repositorioFavorito, RepositorioUsuario repositorioUsuario, repositorioLibros repositorioLibros){
        this.repositorioFavorito = repositorioFavorito;
        this.repositorioUsuario = repositorioUsuario;
        this.repositorioLibros = repositorioLibros;
    }

    public boolean agregaLibroFavorito(FavoritoDTO objeDto){
        //extraemos lso datos del objeto
        String emailCliente = objeDto.emailCliente();
        long idLibro = Long.parseLong(objeDto.idLibroAgregar());

        //recuperamos usuario y lirbo
        Usuario usuario = repositorioUsuario.findByCorreoElectronico(emailCliente);
        Libro libroFav = repositorioLibros.findByIdLibro(idLibro);

        if(usuario.getFavorito() == null){
            System.out.println("Usuario: " + usuario.getNombreUsuario() + "no cuenta con apartado favorito \n creando");
            Favorito favorito = new Favorito();
            //agregamos solo un libro
            favorito.setTotal_libros(1);
            favorito.setLibros(libroFav);
            usuario.setFavorito(favorito);

            //guardamos los cambios
            repositorioUsuario.save(usuario);
            repositorioFavorito.save(favorito);
            
            return true;
        }
        
        //verificamos si el libro existe dentro de sus favoritos
        Favorito favorito = usuario.getFavorito();
        if(favorito.existeDentro(libroFav)){
            return false;
        }
        
        favorito.setTotal_libros(1);
        favorito.setLibros(libroFav);
        
        //guardamos
        repositorioUsuario.save(usuario);
        repositorioFavorito.save(favorito);
        return true;
    }
}
