package com.example.catalogo.serviciotest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import com.example.catalogo.dato.RepositorioUsuario;
import com.example.catalogo.dtos.UsuarioDTO;
import com.example.catalogo.servicio.ServicioUsuario;
import com.example.catalogo.servicio.entidades.Usuario;

@ExtendWith(MockitoExtension.class)
public class ServicioUsuarioTest {
    @Mock
    private RepositorioUsuario repositorioUsuario;

    @InjectMocks
    private ServicioUsuario servicioUsuario;

    @Test
    void guardarUsuarioInvalido() {
        // given: hay un usuario que quiere ser registrado en la base de datos
        UsuarioDTO usuario1 = new UsuarioDTO(null, null, "juan", null);
        
        // Le decimos a Mockito: "No importa qué usuario intenten guardar, simula que la
        // BD explota"
        when(repositorioUsuario.save(any(Usuario.class)))
                .thenThrow(new RuntimeException("Error de base de datos por duplicado o nulos"));

        // when, trato de meter otro usuario con el mismo correo electronico deberia
        // lanzar un error y retornar false
        boolean aceptado = servicioUsuario.guardarUsuarioBD(usuario1);

        // then: capturamos el valor de falso ya que el usuario no se pudo agregar
        // dentro de la bd
        assertFalse(aceptado);
    }


@Test
void guardarUsuarioExitoso() {
    // given: Tenemos un DTO con datos correctos
    UsuarioDTO usuarioNuevo = new UsuarioDTO(null, "maria", "maria@email.com", "USER");
    
    // Creamos el objeto que simulará ser el resultado de la base de datos
    Usuario usuarioSimulado = new Usuario(null, "maria", "maria@email.com", "USER");
    
    // Configuramos Mockito: Si guardan cualquier Usuario, responde con el simulado (sin errores)
    when(repositorioUsuario.save(any(Usuario.class))).thenReturn(usuarioSimulado);

    // when: Intentamos guardar el usuario en el servicio
    boolean aceptado = servicioUsuario.guardarUsuarioBD(usuarioNuevo);

    // then: El resultado debe ser verdadero porque no hubo excepciones
    assertTrue(aceptado);
    
    // EXTRA: Verificamos que el repositorio realmente fue llamado exactamente 1 vez
    verify(repositorioUsuario, times(1)).save(any(Usuario.class));
}
}
