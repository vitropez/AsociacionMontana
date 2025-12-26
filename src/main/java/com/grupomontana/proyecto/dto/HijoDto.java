package com.grupomontana.proyecto.dto;



import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class HijoDto {

    private Long id;

    @NotBlank
    private String nombre;

    private LocalDate fechaNacimiento;

    private Long socioId;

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

    public Long getSocioId() {
        return socioId;
    }

    public void setSocioId(Long socioId) {
        this.socioId = socioId;
    }

    // getters y setters
    
}

