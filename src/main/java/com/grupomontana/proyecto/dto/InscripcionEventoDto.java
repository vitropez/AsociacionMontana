package com.grupomontana.proyecto.dto;


public class InscripcionEventoDto {

    private Long id;
    private Long eventoId;
    private Long socioId;
    private Long hijoId;
    private boolean pagado;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getEventoId() {
        return eventoId;
    }
    public void setEventoId(Long eventoId) {
        this.eventoId = eventoId;
    }
    public Long getSocioId() {
        return socioId;
    }
    public void setSocioId(Long socioId) {
        this.socioId = socioId;
    }
    public Long getHijoId() {
        return hijoId;
    }
    public void setHijoId(Long hijoId) {
        this.hijoId = hijoId;
    }
    public boolean isPagado() {
        return pagado;
    }
    public void setPagado(boolean pagado) {
        this.pagado = pagado;
    }

    // getters y setters
    
}

