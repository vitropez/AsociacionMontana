package com.grupomontana.proyecto.Repositorio;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grupomontana.proyecto.modelo.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {
long countByFechaAfter(LocalDate fecha);

}

