package com.grupomontana.proyecto.Controllers;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.grupomontana.proyecto.Services.SocioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;


import com.grupomontana.proyecto.modelo.Socio;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

import com.grupomontana.proyecto.dto.SocioDto;
import com.grupomontana.proyecto.mapper.SocioMapper;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    private final SocioService socioService;

    public SocioController(SocioService socioService) {
        this.socioService = socioService;
    }

    @GetMapping
    public List<SocioDto> listar() {
        return socioService.listar().stream()
                .map(SocioMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public SocioDto obtener(@PathVariable Long id) {
        return SocioMapper.toDto(socioService.obtener(id));
    }

    @PostMapping
    public SocioDto crear(@RequestBody Socio socio) {
        return SocioMapper.toDto(socioService.crear(socio));
    }

    @PutMapping("/{id}")
    public SocioDto actualizar(@PathVariable Long id, @RequestBody Socio socio) {
        return SocioMapper.toDto(socioService.actualizar(id, socio));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        socioService.eliminar(id);
    }

    // Dashboard
    @GetMapping("/count")
    public long contarSocios() {
        return socioService.contarSocios();
    }

    @GetMapping("/count/activos")
    public long contarActivos() {
        return socioService.contarSociosActivos();
    }
}

