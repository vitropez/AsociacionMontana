package com.grupomontana.proyecto.mapper;

import com.grupomontana.proyecto.dto.InscripcionEventoDto;
import com.grupomontana.proyecto.modelo.InscripcionEvento;


public class InscripcionEventoMapper {

    public static InscripcionEventoDto toDto(InscripcionEvento ins) {
        if (ins == null) return null;
        InscripcionEventoDto dto = new InscripcionEventoDto();
        dto.setId(ins.getId());
        dto.setEventoId(ins.getEvento() != null ? ins.getEvento().getId() : null);
        dto.setSocioId(ins.getSocio() != null ? ins.getSocio().getId() : null);
        dto.setHijoId(ins.getHijo() != null ? ins.getHijo().getId() : null);
        dto.setPagado(ins.isPagado());
        return dto;
    }
}

