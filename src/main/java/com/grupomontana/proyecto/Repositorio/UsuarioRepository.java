package com.grupomontana.proyecto.Repositorio;


import org.springframework.data.jpa.repository.JpaRepository;

import com.grupomontana.proyecto.modelo.RolUsuario;
import com.grupomontana.proyecto.modelo.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmail(String email);
    Optional<Usuario> findByEmail(String email);
    long countByRol(RolUsuario rol);


}




