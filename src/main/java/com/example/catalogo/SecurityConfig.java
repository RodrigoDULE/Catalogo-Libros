package com.example.catalogo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration 
@EnableWebSecurity 
public class SecurityConfig {
    
    @Bean 
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http
            // Deshabilita CSRF si estás construyendo una API REST sin estado (muy común con React/Auth0)
            .csrf(csrf -> csrf.disable()) 
            .authorizeHttpRequests(auth -> auth
                // 1. Defines las rutas públicas aquí:
                //Con los asteriscos decimos que todos los endpoints que comience con /api/publica/ son publicas y no necesitan validacion de ningun token
                .requestMatchers("/api/controladorLibros/api/publica/todos").permitAll() 
                
                // 2. Cualquier otra ruta requerirá autenticación:
                .anyRequest().authenticated() 
            );

        return http.build();
    }
}
