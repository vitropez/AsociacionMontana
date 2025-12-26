package com.grupomontana.proyecto.Controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grupomontana.proyecto.Services.EventoService;
import com.grupomontana.proyecto.dto.EventoDto;
import com.grupomontana.proyecto.mapper.EventoMapper;
import com.grupomontana.proyecto.modelo.Evento;
import com.grupomontana.proyecto.modelo.TipoEvento;



@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public List<EventoDto> listar() {
        return eventoService.listar().stream()
                .map(EventoMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public EventoDto obtener(@PathVariable Long id) {
        return EventoMapper.toDto(eventoService.obtener(id));
    }

    @PostMapping
    public EventoDto crear(@RequestBody Evento evento) {
        return EventoMapper.toDto(eventoService.crear(evento));
    }

    @PutMapping("/{id}")
    public EventoDto actualizar(@PathVariable Long id, @RequestBody Evento evento) {
        return EventoMapper.toDto(eventoService.actualizar(id, evento));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        eventoService.eliminar(id);
    }

    // Dashboard
    @GetMapping("/countProximos")
    public long contarProximos() {
        return eventoService.contarProximosEventos();
    }
    @GetMapping("/tipos")
public List<String> listarTipos() {
    return Arrays.stream(TipoEvento.values())
            .map(Enum::name)
            .toList();
}
}

