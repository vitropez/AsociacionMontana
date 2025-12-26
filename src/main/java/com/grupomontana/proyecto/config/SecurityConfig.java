package com.grupomontana.proyecto.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.grupomontana.proyecto.Services.UsuarioDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final UsuarioDetailsService usuarioDetailsService;

    public SecurityConfig(UsuarioDetailsService usuarioDetailsService) {
        this.usuarioDetailsService = usuarioDetailsService;
    }
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    http
        .csrf(csrf -> csrf.disable())
        .userDetailsService(usuarioDetailsService)

        .headers(headers -> headers
                .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))

        .authorizeHttpRequests(auth -> auth
                // Páginas públicas
                .requestMatchers(
                        "/",                
                        "/index.html",      
                        "/paginaInicio.html",
                        "/login.html",
                        "/registro.html",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/img/**",          // ← AÑADIDO AQUÍ
                        "/favicon.ico",
                        "/api/usuarios/registro")
                .permitAll()

                // ADMIN → acceso total
                .requestMatchers("/api/socios/**").hasRole("ADMIN")

                // SOCIO y ADMIN → acceso a eventos e inscripciones
                .requestMatchers("/api/eventos/**").hasAnyRole("SOCIO", "ADMIN")
                .requestMatchers("/api/inscripciones/**").hasAnyRole("SOCIO", "ADMIN")

                // USUARIO → NO puede acceder a nada más
                .requestMatchers(
                        "/socios.html",
                        "/eventos.html",
                        "/equipos.html",
                        "/hijo.html")
                .hasAnyRole("SOCIO", "ADMIN")

                // H2-console
                .requestMatchers("/h2-console/**").permitAll()

                // Cualquier otra ruta requiere autenticación
                .anyRequest().authenticated())

        .formLogin(form -> form
                .loginPage("/login.html")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/paginaInicio.html", true)
                .permitAll())

        .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login.html?logout")
                .permitAll());

    return http.build();
}

@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
}