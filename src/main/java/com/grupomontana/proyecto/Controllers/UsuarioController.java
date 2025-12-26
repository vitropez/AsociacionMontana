package com.grupomontana.proyecto.Controllers;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.grupomontana.proyecto.Services.UsuarioService;
import com.grupomontana.proyecto.dto.SocioDto;
import com.grupomontana.proyecto.dto.UsuarioDto;
import com.grupomontana.proyecto.mapper.SocioMapper;
import com.grupomontana.proyecto.mapper.UsuarioMapper;
import com.grupomontana.proyecto.modelo.Socio;
import com.grupomontana.proyecto.modelo.Usuario;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/registro")
    public UsuarioDto registrar(@Valid @RequestBody UsuarioDto dto) {
        Usuario u = UsuarioMapper.toEntity(dto);
        Usuario creado = usuarioService.registrarUsuario(u);
        return UsuarioMapper.toDto(creado);
    }

    @PostMapping("/{id}/convertir-socio")
    public SocioDto convertirEnSocio(
            @PathVariable Long id,
            @RequestParam Double cuota
    ) {
        Socio socio = usuarioService.convertirEnSocio(id, cuota);
        return SocioMapper.toDto(socio);
    }
}
