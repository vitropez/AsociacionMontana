package com.grupomontana.proyecto.mapper;



import com.grupomontana.proyecto.dto.HijoDto;
import com.grupomontana.proyecto.modelo.Hijo;


public class HijoMapper {

    public static HijoDto toDto(Hijo hijo) {
        if (hijo == null) return null;
        HijoDto dto = new HijoDto();
        dto.setId(hijo.getId());
        dto.setNombre(hijo.getNombre());
        dto.setFechaNacimiento(hijo.getFechaNacimiento());
        dto.setSocioId(hijo.getSocio() != null ? hijo.getSocio().getId() : null);
        return dto;
    }
}

