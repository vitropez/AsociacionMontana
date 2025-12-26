package com.grupomontana.proyecto.Services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.grupomontana.proyecto.Repositorio.EventoRepository;
import com.grupomontana.proyecto.modelo.Evento;


@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    public List<Evento> listar() {
        return eventoRepository.findAll();
    }

    public Evento obtener(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));
    }

    public Evento crear(Evento evento) {
        return eventoRepository.save(evento);
    }

    public Evento actualizar(Long id, Evento evento) {
        Evento existente = obtener(id);
        existente.setTitulo(evento.getTitulo());
        existente.setDescripcion(evento.getDescripcion());
        existente.setFecha(evento.getFecha());
        existente.setTipo(evento.getTipo());
        existente.setPlazasDisponibles(evento.getPlazasDisponibles());
        return eventoRepository.save(existente);
    }

    public void eliminar(Long id) {
        eventoRepository.deleteById(id);
    }

    public long contarProximosEventos() {
        return eventoRepository.countByFechaAfter(LocalDate.now());
    }
}
