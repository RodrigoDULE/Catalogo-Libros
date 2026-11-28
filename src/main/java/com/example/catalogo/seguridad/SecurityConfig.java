package com.example.catalogo.seguridad;

/*
    Generado con IA
    Configuracion de Spring Securty
    Aqui se definen que rutas son las publicas y cuales son la rutas proteegidas, desactivamoss las sesionies por 
    defecto e inyectamos el filtro de JWT
*/

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable()) // Desactivar CSRF ya que usamos tokens
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/controladorLibros/api/publica/**").permitAll() // Rutas públicas (Login/Registro)
                        .requestMatchers("/api/usuario/**", "/error").permitAll() // Rutas públicas (Login/Registro)
                        .requestMatchers(HttpMethod.POST, "/api/controladorLibros/agregarLibroAdmin")
                        .hasAuthority("ROLE_administrador")
                        .requestMatchers(HttpMethod.POST, "/api/carritoCompra/agregaCarrito").authenticated()
                        .anyRequest().authenticated() // El resto requiere token
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS) // Política sin estado
                )
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt ->
                        jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())));

        return http.build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter authoritiesConverter = new JwtGrantedAuthoritiesConverter();
        authoritiesConverter.setAuthoritiesClaimName("https://tu-proyecto.com/roles");
        authoritiesConverter.setAuthorityPrefix("ROLE_");

        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);
        return converter;
    }
}
