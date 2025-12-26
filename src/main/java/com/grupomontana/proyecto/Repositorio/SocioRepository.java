package com.grupomontana.proyecto.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grupomontana.proyecto.modelo.Socio;

public interface SocioRepository extends JpaRepository<Socio, Long> {
}

