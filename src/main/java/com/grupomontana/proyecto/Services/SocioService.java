package com.grupomontana.proyecto.Services;


import com.grupomontana.proyecto.Repositorio.SocioRepository;
import com.grupomontana.proyecto.Repositorio.UsuarioRepository;
import com.grupomontana.proyecto.modelo.RolUsuario;
import com.grupomontana.proyecto.modelo.Socio;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class SocioService {

    private final SocioRepository socioRepository;
    private final UsuarioRepository usuarioRepository;

    public SocioService(SocioRepository socioRepository, UsuarioRepository usuarioRepository) {
        this.socioRepository = socioRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Socio> listar() {
        return socioRepository.findAll();
    }

    public Socio obtener(Long id) {
        return socioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Socio no encontrado"));
    }

    public Socio crear(Socio socio) {
        return socioRepository.save(socio);
    }

    public Socio actualizar(Long id, Socio socio) {
        Socio existente = obtener(id);
        existente.setCuotaPagada(socio.getCuotaPagada());
        existente.setFechaAlta(socio.getFechaAlta());
        return socioRepository.save(existente);
    }

    public void eliminar(Long id) {
        socioRepository.deleteById(id);
    }

    public long contarSocios() {
        return socioRepository.count();
    }

    public long contarSociosActivos() {
        return usuarioRepository.countByRol(RolUsuario.SOCIO);
    }
}
