package com.example.catalogo.servicio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.catalogo.dato.RepositorioFavorito;
import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.dtos.FavoritoDTO;
import com.example.catalogo.dtos.LibroDTO;
import com.example.catalogo.servicio.entidades.Favorito;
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
        String auth0ID = objeDto.auth0ID();
        long idLibro = Long.parseLong(objeDto.idLibroAgregar());

        //recuperamos usuario y lirbo
        Usuario usuario = repositorioUsuario.findByauth0ID(auth0ID);
        Libro libroFav = repositorioLibros.findByIdLibro(idLibro);

        if(usuario.getFavorito() == null){
            System.out.println("Usuario: " + usuario.getNombreUsuario() + " no cuenta con apartado favorito \n creando");
            Favorito favorito = new Favorito();
            //agregamos solo un libro
            favorito.setTotal_libros(1);
            favorito.setLibros(libroFav);
            usuario.setFavorito(favorito);

            /*guardamos los cambios, error ya que trata de guardar favoritos que aun es null
            repositorioUsuario.save(usuario);
            repositorioFavorito.save(favorito);*/

            repositorioFavorito.save(favorito);
            repositorioUsuario.save(usuario);
            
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
        repositorioFavorito.save(favorito);
        repositorioUsuario.save(usuario);
        return true;
    }

    public List<LibroDTO> recuperaFavoritos(String identificador){
        Usuario usuario = repositorioUsuario.findByauth0ID(identificador);
        List<Libro> favoritosUsuario = usuario.getFavorito().getLibros();
        List<LibroDTO> librosFront = new ArrayList<>();

        favoritosUsuario.forEach(lib -> {
            System.out.println("LibroFavorito retornado: " + lib);
            librosFront.add(new LibroDTO(lib.getIdLibro(), lib.getnomLib(), lib.getAutorLibro(), lib.getPrecio(), lib.getImagen(), lib.getSinopsis(), lib.getDisponibles()));
        });

        return librosFront;
    }

    public boolean borrarFavorito(String auth0ID, String idLibroAgregar){
        Usuario user = repositorioUsuario.findByauth0ID(auth0ID);
        long idLibro = Long.parseLong(idLibroAgregar);
        Libro lib = repositorioLibros.findByIdLibro(idLibro);

        Favorito fav = user.getFavorito();
        if(fav == null){
            return false;
        }

        if(fav.existeDentro(lib)){
            if(fav.eliminaLibro(lib)){
                
                repositorioFavorito.save(fav);
                repositorioUsuario.save(user);

                return true;
            }
        }

        return false;
    }
}
