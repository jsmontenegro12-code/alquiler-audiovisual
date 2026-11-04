package com.example.alquileraudiovisual.application.services;

import com.example.alquileraudiovisual.application.ports.in.EquipoUseCase;
import com.example.alquileraudiovisual.application.ports.out.EquipoRepository;
import com.example.alquileraudiovisual.domain.models.Equipo;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EquipoService implements EquipoUseCase {

    private final EquipoRepository equipoRepository;

    @Override
    @CacheEvict(value = "equipos", allEntries = true)
    public Equipo crearEquipo(Equipo equipo) {
        equipo.setActivo(true);
        if (equipo.getEstado() == null) {
            equipo.setEstado("DISPONIBLE");
        }
        return equipoRepository.save(equipo);
    }

    @Override
    @Cacheable(value = "equipos")
    public List<Equipo> obtenerEquiposActivos() {
        return equipoRepository.findActiveEquipos();
    }

    @Override
    public Optional<Equipo> obtenerEquipoPorId(Long id) {
        return equipoRepository.findEquipoById(id);
    }

    @Override
    public List<Equipo> obtenerEquiposPorCategoria(Long categoriaId) {
        return equipoRepository.findByCategoriaId(categoriaId);
    }

    @Override
    @CacheEvict(value = "equipos", allEntries = true)
    public Equipo actualizarEquipo(Long id, Equipo equipo) {
        return equipoRepository.findEquipoById(id)
                .map(existente -> {
                    existente.setNombre(equipo.getNombre());
                    existente.setMarca(equipo.getMarca());
                    existente.setModelo(equipo.getModelo());
                    existente.setNumeroSerie(equipo.getNumeroSerie());
                    existente.setPrecioDia(equipo.getPrecioDia());
                    existente.setCategoriaId(equipo.getCategoriaId());
                    if (equipo.getEstado() != null) {
                        existente.setEstado(equipo.getEstado());
                    }
                    return equipoRepository.save(existente);
                })
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + id));
    }

    @Override
    @CacheEvict(value = "equipos", allEntries = true)
    public void eliminarEquipo(Long id) {
        equipoRepository.findEquipoById(id).ifPresent(equipo -> {
            equipo.setActivo(false);
            equipoRepository.save(equipo);
        });
    }
}