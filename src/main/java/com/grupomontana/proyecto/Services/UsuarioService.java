package com.grupomontana.proyecto.Services;

import java.time.LocalDate;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.grupomontana.proyecto.Repositorio.SocioRepository;
import com.grupomontana.proyecto.Repositorio.UsuarioRepository;
import com.grupomontana.proyecto.modelo.RolUsuario;
import com.grupomontana.proyecto.modelo.Socio;
import com.grupomontana.proyecto.modelo.Usuario;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final SocioRepository socioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          SocioRepository socioRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.socioRepository = socioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registrarUsuario(Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        String encoded = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(encoded);
        usuario.setRol(RolUsuario.USUARIO);
        return usuarioRepository.save(usuario);
    }

    public Socio convertirEnSocio(Long usuarioId, Double cuota) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setRol(RolUsuario.SOCIO);

        Socio socio = new Socio();
        socio.setUsuario(usuario);
        socio.setFechaAlta(LocalDate.now());
        socio.setCuotaPagada(cuota);

        return socioRepository.save(socio);
    }
}

