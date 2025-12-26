package com.grupomontana.proyecto.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class Hijo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private LocalDate fechaNacimiento;

    @ManyToOne
    @JoinColumn(name = "socio_id")
    private Socio socio;

    @OneToMany(mappedBy = "hijo")
    private List<InscripcionEvento> inscripciones;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public List<InscripcionEvento> getInscripciones() {
        return inscripciones;
    }

    public void setInscripciones(List<InscripcionEvento> inscripciones) {
        this.inscripciones = inscripciones;
    }

    // Getters y setters
    
}
