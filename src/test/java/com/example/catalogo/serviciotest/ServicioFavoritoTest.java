package com.example.catalogo.serviciotest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.catalogo.dato.RepositorioFavorito;
import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dato.repositorioLibros;
import com.example.catalogo.servicio.ServicioFavorito;
import com.example.catalogo.servicio.entidades.Favorito;
import com.example.catalogo.servicio.entidades.FavoritoDTO;
import com.example.catalogo.servicio.entidades.Libro;
import com.example.catalogo.servicio.entidades.Usuario;

@ExtendWith(MockitoExtension.class)
public class ServicioFavoritoTest {
    @Mock
    private RepositorioFavorito repositorioFavorito;
    @Mock
    private RepositorioUsuario repositorioUsuario;
    @Mock
    private repositorioLibros repositorioLibros;

    @InjectMocks
    private ServicioFavorito seriviciofavorito;

    @Test
    void agregarFavoritosDuplicados() {
        // given: tengo un libro existente dentro de mis favoritos
        FavoritoDTO fav1 = new FavoritoDTO("1", "juan");

        Usuario user = new Usuario();
        Favorito fav = new Favorito();
        Libro lib1 = new Libro();

        when(repositorioUsuario.findByCorreoElectronico("juan")).thenReturn(user);
        when(repositorioLibros.findByIdLibro(1)).thenReturn(lib1);
        // org.mockito.exceptions.misusing.UnnecessaryStubbingException: exception de
        // simulacion inncesaria, regaño de mockito
        // when(repositorioFavorito.findByIdFavorito(1)).thenReturn(fav);

        fav.setLibros(lib1);
        user.setFavorito(fav);

        // when
        boolean ver = seriviciofavorito.agregaLibroFavorito(fav1);

        // THEN
        assertFalse(ver);
    }

    @Test
    void agregarFavoritoClienteNuevo() {
        // given: dado que soy neuvo usuarioy deseao agregar un libro a mis favoritos
        FavoritoDTO fav1 = new FavoritoDTO("1", "juan");
        Usuario user = new Usuario();
        when(repositorioUsuario.findByCorreoElectronico("juan")).thenReturn(user);

        // when
        boolean ver = seriviciofavorito.agregaLibroFavorito(fav1);

        // THEN
        assertTrue(ver);
    }

    @Test
    void agregarFavoritoNuevo(){
        // given: tengo un libro existente dentro de mis favoritos
        FavoritoDTO fav1 = new FavoritoDTO("1", "juan");

        Usuario user = new Usuario();
        Favorito fav = new Favorito();
        Libro lib1 = new Libro();

        when(repositorioUsuario.findByCorreoElectronico("juan")).thenReturn(user);
        when(repositorioLibros.findByIdLibro(1)).thenReturn(lib1);
        // org.mockito.exceptions.misusing.UnnecessaryStubbingException: exception de
        // simulacion inncesaria, regaño de mockito
        // when(repositorioFavorito.findByIdFavorito(1)).thenReturn(fav);

        user.setFavorito(fav);

        // when
        boolean ver = seriviciofavorito.agregaLibroFavorito(fav1);

        // THEN
        assertTrue(ver);
    }
}
