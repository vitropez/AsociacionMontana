package com.grupomontana.proyecto.modelo;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;
@Enumerated(EnumType.STRING)
private RolUsuario rol = RolUsuario.USUARIO;


    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro = LocalDate.now();

 @OneToOne(mappedBy = "usuario", fetch = FetchType.LAZY)
private Socio socio;



    // GETTERS
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public RolUsuario getRol() { return rol; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public Socio getSocio() { return socio; }

    // SETTERS
    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRol(RolUsuario rol) { this.rol = rol; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public void setSocio(Socio socio) { this.socio = socio; }
}


    