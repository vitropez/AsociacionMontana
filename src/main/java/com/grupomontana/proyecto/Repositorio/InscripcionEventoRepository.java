package com.grupomontana.proyecto.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grupomontana.proyecto.modelo.Evento;
import com.grupomontana.proyecto.modelo.Hijo;
import com.grupomontana.proyecto.modelo.InscripcionEvento;
import com.grupomontana.proyecto.modelo.Socio;
import java.util.List;
public interface InscripcionEventoRepository extends JpaRepository<InscripcionEvento, Long> {
     List<InscripcionEvento> findByEvento(Evento evento);

    List<InscripcionEvento> findBySocio(Socio socio);

    List<InscripcionEvento> findByHijo(Hijo hijo);

    boolean existsByEventoAndSocio(Evento evento, Socio socio);

    boolean existsByEventoAndHijo(Evento evento, Hijo hijo);
}

