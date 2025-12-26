package com.grupomontana.proyecto.dto;




import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SocioDto {

    private Long id;
    private Long usuarioId;
    private LocalDate fechaAlta;
    private Double cuotaPagada;

    private List<HijoDto> hijos = new ArrayList<>();

    public SocioDto() {
    }

    public SocioDto(Long id, Long usuarioId, LocalDate fechaAlta, Double cuotaPagada, List<HijoDto> hijos) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.fechaAlta = fechaAlta;
        this.cuotaPagada = cuotaPagada;
        this.hijos = hijos != null ? hijos : new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Double getCuotaPagada() {
        return cuotaPagada;
    }

    public void setCuotaPagada(Double cuotaPagada) {
        this.cuotaPagada = cuotaPagada;
    }

    public List<HijoDto> getHijos() {
        return hijos;
    }

    public void setHijos(List<HijoDto> hijos) {
        this.hijos = hijos != null ? hijos : new ArrayList<>();
    }
}
