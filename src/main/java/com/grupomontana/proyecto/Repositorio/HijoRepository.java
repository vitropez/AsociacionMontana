package com.grupomontana.proyecto.Repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grupomontana.proyecto.modelo.Hijo;

public interface HijoRepository extends JpaRepository<Hijo, Long> {
List<Hijo> findBySocioId(Long socioId);
}

