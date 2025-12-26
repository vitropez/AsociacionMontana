package com.grupomontana.proyecto.modelo;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaAlta;
    private Double cuotaPagada;

@OneToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "usuario_id")
private Usuario usuario;



    @OneToMany(mappedBy = "socio", cascade = CascadeType.ALL)
    private List<Hijo> hijos;

    @OneToMany(mappedBy = "socio")
    private List<InscripcionEvento> inscripciones;

  public void setUsuario(Usuario usuario) {
    this.usuario = usuario;
}

public void setFechaAlta(LocalDate fechaAlta) {
    this.fechaAlta = fechaAlta;
}

public void setCuotaPagada(Double cuotaPagada) {
    this.cuotaPagada = cuotaPagada;
}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public Double getCuotaPagada() {
        return cuotaPagada;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public List<Hijo> getHijos() {
        return hijos;
    }

    public void setHijos(List<Hijo> hijos) {
        this.hijos = hijos;
    }

    public List<InscripcionEvento> getInscripciones() {
        return inscripciones;
    }

    public void setInscripciones(List<InscripcionEvento> inscripciones) {
        this.inscripciones = inscripciones;
    }

    // Getters y setters
    
}
