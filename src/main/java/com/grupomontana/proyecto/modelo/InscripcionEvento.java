package com.grupomontana.proyecto.modelo;
import jakarta.persistence.*;

@Entity
public class InscripcionEvento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "evento_id")
    private Evento evento;

    @ManyToOne
    @JoinColumn(name = "socio_id")
    private Socio socio;

    @ManyToOne
    @JoinColumn(name = "hijo_id")
    private Hijo hijo;

    private boolean pagado;

    public void setSocio(Socio socio2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setSocio'");
    }

    public void setEvento(Evento evento2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setEvento'");
    }

    public void setPagado(boolean b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setPagado'");
    }

    public void setHijo(Hijo hijo2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setHijo'");
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Evento getEvento() {
        return evento;
    }

    public Socio getSocio() {
        return socio;
    }

    public Hijo getHijo() {
        return hijo;
    }

    public boolean isPagado() {
        return pagado;
    }

    // Getters y setters
    
}
