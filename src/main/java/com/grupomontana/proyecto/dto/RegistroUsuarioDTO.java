package com.grupomontana.proyecto.dto;


import com.grupomontana.proyecto.modelo.RolUsuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RegistroUsuarioDTO {

    @NotBlank
    private String nombre;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @NotNull
    private RolUsuario rol; // ADMIN, SOCIO, USUARIO

    // Getters y setters
}

