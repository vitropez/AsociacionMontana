package com.grupomontana.proyecto.mapper;

import com.grupomontana.proyecto.dto.EventoDto;
import com.grupomontana.proyecto.modelo.Evento;
import com.grupomontana.proyecto.modelo.TipoEvento;




public class EventoMapper {

    public static EventoDto toDto(Evento evento) {
        if (evento == null) return null;
        EventoDto dto = new EventoDto();
        dto.setId(evento.getId());
        dto.setTitulo(evento.getTitulo());
        dto.setDescripcion(evento.getDescripcion());
        dto.setFecha(evento.getFecha());
        dto.setPlazasDisponibles(evento.getPlazasDisponibles());
        dto.setTipo(evento.getTipo() != null ? evento.getTipo().name() : null);
        return dto;
    }

    public static Evento toEntity(EventoDto dto) {
        if (dto == null) return null;
        Evento e = new Evento();
        e.setId(dto.getId());
        e.setTitulo(dto.getTitulo());
        e.setDescripcion(dto.getDescripcion());
        e.setFecha(dto.getFecha());
        e.setPlazasDisponibles(dto.getPlazasDisponibles());
        e.setTipo(dto.getTipo() != null ? TipoEvento.valueOf(dto.getTipo()) : null);
        return e;
    }
}

