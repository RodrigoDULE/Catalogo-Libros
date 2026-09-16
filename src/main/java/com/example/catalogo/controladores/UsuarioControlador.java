package com.example.catalogo.controladores;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalogo.dtos.UsuarioDTO;
import com.example.catalogo.servicio.ServicioUsuario;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("api/usuario")
@CrossOrigin(origins = "http://localhost:5173")
public class UsuarioControlador {
    
    private final ServicioUsuario servicioUsuario;

    public UsuarioControlador(ServicioUsuario servicioUsuario){
        this.servicioUsuario = servicioUsuario;
    }
    //porque voy a meter un usuario dentro de la bd
    @PostMapping("/registro")
    public boolean getMethodName(@RequestBody UsuarioDTO param) {
        System.out.println("Parametro: " + param.auth0ID()); 
        System.out.println("Parametro: " + param.nombreUsuario()); 
        System.out.println("Parametro: " + param.correoElectronico()); 
        System.out.println("Parametro: " + param.rolUsuario()); 
        return servicioUsuario.guardarUsuarioBD(param);
    }

    @GetMapping("/recuperaUsuario")
    public UsuarioDTO getMethodName(@RequestParam String idUsuario) {
        return servicioUsuario.recuperaUsuario(idUsuario);
    }
    
    
}
