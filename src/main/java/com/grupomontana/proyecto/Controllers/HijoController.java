package com.grupomontana.proyecto.Controllers;

import com.grupomontana.proyecto.modelo.Hijo;
import com.grupomontana.proyecto.Services.HijoService;
import com.grupomontana.proyecto.dto.HijoDto;
import com.grupomontana.proyecto.mapper.HijoMapper;




import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hijos")
public class HijoController {

    private final HijoService hijoService;

    public HijoController(HijoService hijoService) {
        this.hijoService = hijoService;
    }

    @GetMapping
    public List<HijoDto> listar() {
        return hijoService.listar().stream()
                .map(HijoMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public HijoDto obtener(@PathVariable Long id) {
        return HijoMapper.toDto(hijoService.obtener(id));
    }

    @PostMapping
    public HijoDto crear(@RequestBody Hijo hijo) {
        return HijoMapper.toDto(hijoService.crear(hijo));
    }

    @PutMapping("/{id}")
    public HijoDto actualizar(@PathVariable Long id, @RequestBody Hijo hijo) {
        return HijoMapper.toDto(hijoService.actualizar(id, hijo));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        hijoService.eliminar(id);
    }
    @PostMapping("/socio/{socioId}")
public HijoDto crearParaSocio(@PathVariable Long socioId, @RequestBody HijoDto dto) {
    return HijoMapper.toDto(hijoService.crearParaSocio(socioId, dto));
}
@GetMapping("/socio/{socioId}")
public List<HijoDto> listarPorSocio(@PathVariable Long socioId) {
    return hijoService.listarPorSocio(socioId)
            .stream()
            .map(HijoMapper::toDto)
            .toList();
}


}

