package com.grupomontana.proyecto.Services;

import org.springframework.stereotype.Service;

import com.grupomontana.proyecto.Repositorio.EventoRepository;
import com.grupomontana.proyecto.Repositorio.HijoRepository;
import com.grupomontana.proyecto.Repositorio.InscripcionEventoRepository;
import com.grupomontana.proyecto.Repositorio.SocioRepository;
import com.grupomontana.proyecto.modelo.Evento;
import com.grupomontana.proyecto.modelo.Hijo;
import com.grupomontana.proyecto.modelo.InscripcionEvento;
import com.grupomontana.proyecto.modelo.Socio;

import jakarta.transaction.Transactional;
import java.util.List;
@Service
@Transactional
public class InscripcionService {

    private final InscripcionEventoRepository inscripcionRepository;
    private final EventoRepository eventoRepository;
    private final SocioRepository socioRepository;
    private final HijoRepository hijoRepository;

    public InscripcionService(
            InscripcionEventoRepository inscripcionRepository,
            EventoRepository eventoRepository,
            SocioRepository socioRepository,
            HijoRepository hijoRepository
    ) {
        this.inscripcionRepository = inscripcionRepository;
        this.eventoRepository = eventoRepository;
        this.socioRepository = socioRepository;
        this.hijoRepository = hijoRepository;
    }

    public List<InscripcionEvento> listar() {
        return inscripcionRepository.findAll();
    }

    public InscripcionEvento obtener(Long id) {
        return inscripcionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada"));
    }

    public void eliminar(Long id) {
        inscripcionRepository.deleteById(id);
    }

    public InscripcionEvento inscribirSocio(Long socioId, Long eventoId) {
        Socio socio = socioRepository.findById(socioId)
                .orElseThrow(() -> new RuntimeException("Socio no encontrado"));

        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        if (inscripcionRepository.existsByEventoAndSocio(evento, socio)) {
            throw new RuntimeException("El socio ya está inscrito en este evento");
        }

        validarPlazasDisponibles(evento);

        InscripcionEvento ins = new InscripcionEvento();
        ins.setSocio(socio);
        ins.setEvento(evento);
        ins.setPagado(true);

        return inscripcionRepository.save(ins);
    }

    public InscripcionEvento inscribirHijo(Long hijoId, Long eventoId) {
        Hijo hijo = hijoRepository.findById(hijoId)
                .orElseThrow(() -> new RuntimeException("Hijo no encontrado"));

        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        if (inscripcionRepository.existsByEventoAndHijo(evento, hijo)) {
            throw new RuntimeException("El hijo ya está inscrito en este evento");
        }

        validarPlazasDisponibles(evento);

        InscripcionEvento ins = new InscripcionEvento();
        ins.setHijo(hijo);
        ins.setEvento(evento);
        ins.setPagado(true);

        return inscripcionRepository.save(ins);
    }

    private void validarPlazasDisponibles(Evento evento) {
        List<InscripcionEvento> inscripciones = inscripcionRepository.findByEvento(evento);
        if (evento.getPlazasDisponibles() != null &&
                inscripciones.size() >= evento.getPlazasDisponibles()) {
            throw new RuntimeException("No hay plazas disponibles para este evento");
        }
    }
}