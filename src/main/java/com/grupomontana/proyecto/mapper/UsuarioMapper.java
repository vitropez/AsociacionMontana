package com.grupomontana.proyecto.mapper;


import com.grupomontana.proyecto.dto.UsuarioDto;
import com.grupomontana.proyecto.modelo.RolUsuario;
import com.grupomontana.proyecto.modelo.Usuario;

public class UsuarioMapper {

    public static UsuarioDto toDto(Usuario usuario) {
        if (usuario == null) return null;
        UsuarioDto dto = new UsuarioDto();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        dto.setRol(usuario.getRol() != null ? usuario.getRol().name() : null);
        // no exponemos password
        return dto;
    }

    public static Usuario toEntity(UsuarioDto dto) {
        if (dto == null) return null;
        Usuario u = new Usuario();
        u.setId(dto.getId());
        u.setNombre(dto.getNombre());
        u.setEmail(dto.getEmail());
        u.setPassword(dto.getPassword());
        u.setRol(RolUsuario.USUARIO);
        return u;
    }
}

