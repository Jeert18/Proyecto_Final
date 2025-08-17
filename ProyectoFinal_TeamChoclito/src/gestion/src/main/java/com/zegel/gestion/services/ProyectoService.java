package com.zegel.gestion.services;

import com.zegel.gestion.models.Proyecto;
import com.zegel.gestion.repositories.ProyectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;

    public List<Proyecto> getAllProyectos() {
        return proyectoRepository.findAll();
    }

    public Proyecto getProyecto(Long id) {
        return proyectoRepository.findById(id).orElseThrow();
    }

    public Proyecto saveProyecto(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    public Proyecto updateProyecto(Long id, Proyecto proyecto) {
        Proyecto existing = getProyecto(id);
        existing.setNombre(proyecto.getNombre());
        existing.setDescripcion(proyecto.getDescripcion());
        existing.setFechaInicio(proyecto.getFechaInicio());
        existing.setFechaFin(proyecto.getFechaFin());
        existing.setDuracion(proyecto.getDuracion());
        return proyectoRepository.save(existing);
    }

    public void deleteProyecto(Long id) {
        proyectoRepository.deleteById(id);
    }
}