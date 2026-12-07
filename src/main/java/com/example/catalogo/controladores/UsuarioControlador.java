package com.example.catalogo.controladores;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<Boolean> getMethodName(@RequestBody UsuarioDTO param) {
        System.out.println("Parametro: " + param.auth0ID()); 
        System.out.println("Parametro: " + param.nombreUsuario()); 
        System.out.println("Parametro: " + param.correoElectronico()); 
        System.out.println("Parametro: " + param.rolUsuario()); 
        boolean respuesta =  servicioUsuario.guardarUsuarioBD(param);

        if(respuesta){
            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta); //retrona el codigo de estado 201 que es creado
        }

        return ResponseEntity.status(HttpStatus.CONFLICT).body(respuesta); //retrona el codigo de estado 409 conflicto
    }

    @GetMapping("/recuperaUsuario")
    public ResponseEntity<UsuarioDTO> getMethodName(@RequestParam String idUsuario) {
        UsuarioDTO respuesta = servicioUsuario.recuperaUsuario(idUsuario);

        if(respuesta != null){
            return ResponseEntity.status(HttpStatus.OK).body(respuesta); //retorna 200 ok y al usuario
        }else{
            return ResponseEntity.status(HttpStatus.CONFLICT).body(respuesta); //entrega codigo 409
        }
        
    }
    
    
}
