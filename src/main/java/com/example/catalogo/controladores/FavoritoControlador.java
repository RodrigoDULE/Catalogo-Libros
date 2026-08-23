package com.example.catalogo.controladores;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.catalogo.servicio.entidades.FavoritoDTO;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/agregarfavorito")
@CrossOrigin(origins = "http://localhost:5173")
public class FavoritoControlador {
    
    @PostMapping("/libfav")
    public boolean agregarLibroFavorito(@RequestBody FavoritoDTO entity) {
        
        return true;
    }
    
}
