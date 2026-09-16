package com.example.catalogo.servicio;

import org.springframework.stereotype.Service;

import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dtos.UsuarioDTO;
import com.example.catalogo.servicio.entidades.Usuario;

@Service
public class ServicioUsuario {
    private RepositorioUsuario repositarioUsuario;

    public ServicioUsuario(RepositorioUsuario repositorioUsuario) {
        this.repositarioUsuario = repositorioUsuario;
    }

    public boolean guardarUsuarioBD(UsuarioDTO parametro) {
        try {
            repositarioUsuario.save(
                    new Usuario(parametro.nombreUsuario(), parametro.correoElectronico(), parametro.rolUsuario(), parametro.auth0ID()));
            return true;
        } catch (Exception e) {

            System.out.println("Hubo un error al agregar el usuario a la BD");
            return false;
        }
    }

    public UsuarioDTO recuperaUsuario(String idUsuario){
        Usuario user = repositarioUsuario.findByauth0ID(idUsuario);

        return new UsuarioDTO(user.getauth0id(), user.getNombreUsuario(), user.getCorreoElectronico(), user.getRolUsuario());
    }
}
