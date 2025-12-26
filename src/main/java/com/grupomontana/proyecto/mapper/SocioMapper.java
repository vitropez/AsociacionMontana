package com.grupomontana.proyecto.mapper;




import java.util.ArrayList;
import java.util.List;

import com.grupomontana.proyecto.dto.HijoDto;
import com.grupomontana.proyecto.dto.SocioDto;
import com.grupomontana.proyecto.modelo.Hijo;
import com.grupomontana.proyecto.modelo.Socio;
import com.grupomontana.proyecto.modelo.Usuario;

public class SocioMapper {

    // ============================
    //   SOCIO → SOCIO DTO
    // ============================
    public static SocioDto toDto(Socio socio) {
        if (socio == null) {
            return null;
        }

        SocioDto dto = new SocioDto();
        dto.setId(socio.getId());
        dto.setUsuarioId(
                socio.getUsuario() != null ? socio.getUsuario().getId() : null
        );
        dto.setFechaAlta(socio.getFechaAlta());
        dto.setCuotaPagada(socio.getCuotaPagada());

        // Hijos
        List<HijoDto> hijosDto = new ArrayList<>();
        if (socio.getHijos() != null) {
            for (Hijo hijo : socio.getHijos()) {
                hijosDto.add(toHijoDto(hijo));
            }
        }
        dto.setHijos(hijosDto);

        return dto;
    }

    // ============================
    //   SOCIO DTO → SOCIO
    // ============================
    public static Socio toEntity(SocioDto dto, Usuario usuario) {
        if (dto == null) {
            return null;
        }

        Socio socio = new Socio();
        socio.setId(dto.getId());
        socio.setUsuario(usuario);
        socio.setFechaAlta(dto.getFechaAlta());
        socio.setCuotaPagada(dto.getCuotaPagada());

        // Hijos
        List<Hijo> hijos = new ArrayList<>();
        if (dto.getHijos() != null) {
            for (HijoDto hijoDto : dto.getHijos()) {
                hijos.add(toHijoEntity(hijoDto, socio));
            }
        }
        socio.setHijos(hijos);

        return socio;
    }

    // ============================
    //   HIJO → HIJO DTO
    // ============================
    private static HijoDto toHijoDto(Hijo hijo) {
        HijoDto dto = new HijoDto();
        dto.setId(hijo.getId());
        dto.setNombre(hijo.getNombre());
        dto.setFechaNacimiento(hijo.getFechaNacimiento());
        dto.setSocioId(hijo.getSocio() != null ? hijo.getSocio().getId() : null);
        return dto;
    }

    // ============================
    //   HIJO DTO → HIJO
    // ============================
    private static Hijo toHijoEntity(HijoDto dto, Socio socio) {
        Hijo hijo = new Hijo();
        hijo.setId(dto.getId());
        hijo.setNombre(dto.getNombre());
        hijo.setFechaNacimiento(dto.getFechaNacimiento());
        hijo.setSocio(socio);
        return hijo;
    }
}
