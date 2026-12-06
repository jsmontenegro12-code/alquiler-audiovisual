package com.example.alquileraudiovisual.application.services;

import com.example.alquileraudiovisual.application.ports.out.AlquilerRepository;
import com.example.alquileraudiovisual.domain.enums.EstadoAlquiler;
import com.example.alquileraudiovisual.domain.models.Alquiler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AlquilerCronService {

    private final AlquilerRepository alquilerRepository;

    @Scheduled(cron = "${app.scheduling.alquileres-vencidos-cron:0 */10 * * * *}")
    public void auditarAlquileresVencidos() {
        LocalDate hoy = LocalDate.now();
        List<Alquiler> activos = alquilerRepository.findActiveAlquileres();

        long vencidos = activos.stream()
                .filter(alquiler -> alquiler.getEstado() == EstadoAlquiler.ACTIVO)
                .filter(alquiler -> alquiler.getFechaFin() != null && alquiler.getFechaFin().isBefore(hoy))
                .count();

        log.info("[JOB-CRON] Auditoria de alquileres ({}): {} alquiler(es) activo(s) con fechaFin vencida de {} activo(s) total(es).",
                hoy, vencidos, activos.size());
    }
}