package com.example.alquileraudiovisual.application.services;

import com.example.alquileraudiovisual.application.ports.in.AlquilerUseCase;
import com.example.alquileraudiovisual.application.ports.out.AlquilerRepository;
import com.example.alquileraudiovisual.application.ports.out.ClienteRepository;
import com.example.alquileraudiovisual.application.ports.out.EquipoRepository;
import com.example.alquileraudiovisual.domain.enums.EstadoAlquiler;
import com.example.alquileraudiovisual.domain.exceptions.RecursoNoEncontradoException;
import com.example.alquileraudiovisual.domain.exceptions.ReglaDeNegocioException;
import com.example.alquileraudiovisual.domain.models.Alquiler;
import com.example.alquileraudiovisual.domain.models.Cliente;
import com.example.alquileraudiovisual.domain.models.Equipo;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlquilerService implements AlquilerUseCase {

    private final AlquilerRepository alquilerRepository;
    private final ClienteRepository clienteRepository;
    private final EquipoRepository equipoRepository;

    @Override
    @Transactional
    @CacheEvict(value = "equipos", allEntries = true)
    public Alquiler crearAlquiler(Alquiler alquiler) {
        if (alquiler.getFechaInicio() == null || alquiler.getFechaFin() == null) {
            throw new ReglaDeNegocioException("Las fechas de inicio y fin son obligatorias");
        }
        if (alquiler.getFechaFin().isBefore(alquiler.getFechaInicio())) {
            throw new ReglaDeNegocioException("La fecha de fin no puede ser anterior a la fecha de inicio");
        }

        Cliente cliente = clienteRepository.findById(alquiler.getClienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con id: " + alquiler.getClienteId()));
        if (Boolean.FALSE.equals(cliente.getActivo())) {
            throw new ReglaDeNegocioException("El cliente se encuentra inactivo");
        }

        Equipo equipo = equipoRepository.findEquipoById(alquiler.getEquipoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con id: " + alquiler.getEquipoId()));
        if (Boolean.FALSE.equals(equipo.getActivo())) {
            throw new ReglaDeNegocioException("El equipo se encuentra inactivo");
        }
        if (!"DISPONIBLE".equalsIgnoreCase(equipo.getEstado())) {
            throw new ReglaDeNegocioException("El equipo no está disponible para alquiler. Estado actual: " + equipo.getEstado());
        }

        long dias = ChronoUnit.DAYS.between(alquiler.getFechaInicio(), alquiler.getFechaFin());
        if (dias < 1) {
            dias = 1;
        }
        BigDecimal total = equipo.getPrecioDia().multiply(BigDecimal.valueOf(dias));

        equipo.setEstado("ALQUILADO");
        equipoRepository.save(equipo);

        alquiler.setTotal(total);
        alquiler.setEstado(EstadoAlquiler.ACTIVO);
        alquiler.setActivo(true);
        return alquilerRepository.save(alquiler);
    }

    @Override
    public List<Alquiler> obtenerAlquileresActivos() {
        return alquilerRepository.findActiveAlquileres();
    }

    @Override
    public Optional<Alquiler> obtenerAlquilerPorId(Long id) {
        return alquilerRepository.findAlquilerById(id);
    }

    @Override
    @Transactional
    @CacheEvict(value = "equipos", allEntries = true)
    public Alquiler registrarDevolucion(Long id) {
        Alquiler alquiler = alquilerRepository.findAlquilerById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Alquiler no encontrado con id: " + id));

        if (alquiler.getEstado() != EstadoAlquiler.ACTIVO) {
            throw new ReglaDeNegocioException("Solo se puede devolver un alquiler en estado ACTIVO");
        }

        alquiler.setEstado(EstadoAlquiler.DEVUELTO);
        alquiler.setFechaDevolucionReal(LocalDate.now());

        equipoRepository.findEquipoById(alquiler.getEquipoId()).ifPresent(equipo -> {
            equipo.setEstado("DISPONIBLE");
            equipoRepository.save(equipo);
        });

        return alquilerRepository.save(alquiler);
    }

    @Override
    @Transactional
    @CacheEvict(value = "equipos", allEntries = true)
    public Alquiler cancelarAlquiler(Long id) {
        Alquiler alquiler = alquilerRepository.findAlquilerById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Alquiler no encontrado con id: " + id));

        if (alquiler.getEstado() != EstadoAlquiler.ACTIVO) {
            throw new ReglaDeNegocioException("Solo se puede cancelar un alquiler en estado ACTIVO");
        }

        alquiler.setEstado(EstadoAlquiler.CANCELADO);
        alquiler.setActivo(false);

        equipoRepository.findEquipoById(alquiler.getEquipoId()).ifPresent(equipo -> {
            equipo.setEstado("DISPONIBLE");
            equipoRepository.save(equipo);
        });

        return alquilerRepository.save(alquiler);
    }
}