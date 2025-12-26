package com.grupomontana.proyecto.Controllers;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.grupomontana.proyecto.Services.InscripcionService;
import com.grupomontana.proyecto.modelo.InscripcionEvento;
import com.grupomontana.proyecto.dto.InscripcionEventoDto;
import com.grupomontana.proyecto.mapper.InscripcionEventoMapper;

import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    private final InscripcionService inscripcionService;

    public InscripcionController(InscripcionService inscripcionService) {
        this.inscripcionService = inscripcionService;
    }

    @GetMapping
    public List<InscripcionEventoDto> listar() {
        return inscripcionService.listar().stream()
                .map(InscripcionEventoMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public InscripcionEventoDto obtener(@PathVariable Long id) {
        InscripcionEvento ins = inscripcionService.obtener(id);
        return InscripcionEventoMapper.toDto(ins);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        inscripcionService.eliminar(id);
    }

    @PostMapping("/socio")
    public InscripcionEventoDto inscribirSocio(
            @RequestParam Long socioId,
            @RequestParam Long eventoId
    ) {
        InscripcionEvento ins = inscripcionService.inscribirSocio(socioId, eventoId);
        return InscripcionEventoMapper.toDto(ins);
    }

    @PostMapping("/hijo")
    public InscripcionEventoDto inscribirHijo(
            @RequestParam Long hijoId,
            @RequestParam Long eventoId
    ) {
        InscripcionEvento ins = inscripcionService.inscribirHijo(hijoId, eventoId);
        return InscripcionEventoMapper.toDto(ins);
    }
}
