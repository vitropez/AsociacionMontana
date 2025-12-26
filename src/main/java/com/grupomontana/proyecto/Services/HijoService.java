package com.grupomontana.proyecto.Services;

import com.grupomontana.proyecto.Repositorio.HijoRepository;
import com.grupomontana.proyecto.Repositorio.SocioRepository;
import com.grupomontana.proyecto.dto.HijoDto;
import com.grupomontana.proyecto.modelo.Hijo;
import com.grupomontana.proyecto.modelo.Socio;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HijoService {

    private final HijoRepository hijoRepository;
    private final SocioRepository socioRepository;

    public HijoService(HijoRepository hijoRepository, SocioRepository socioRepository) {
        this.hijoRepository = hijoRepository;
        this.socioRepository = socioRepository;
    }

    public List<Hijo> listar() {
        return hijoRepository.findAll();
    }

    public Hijo obtener(Long id) {
        return hijoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hijo no encontrado"));
    }

    public Hijo crear(Hijo hijo) {
        return hijoRepository.save(hijo);
    }

    public Hijo actualizar(Long id, Hijo hijo) {
        Hijo existente = obtener(id);
        existente.setNombre(hijo.getNombre());
        existente.setFechaNacimiento(hijo.getFechaNacimiento());
        return hijoRepository.save(existente);
    }

    public void eliminar(Long id) {
        hijoRepository.deleteById(id);
    }

    public Hijo crearParaSocio(Long socioId, HijoDto dto) {
        Socio socio = socioRepository.findById(socioId)
                .orElseThrow(() -> new RuntimeException("Socio no encontrado"));

        Hijo hijo = new Hijo();
        hijo.setNombre(dto.getNombre());
        hijo.setFechaNacimiento(dto.getFechaNacimiento());
        hijo.setSocio(socio);

        return hijoRepository.save(hijo);
    }
    public List<Hijo> listarPorSocio(Long socioId) {
    return hijoRepository.findBySocioId(socioId);
}

}