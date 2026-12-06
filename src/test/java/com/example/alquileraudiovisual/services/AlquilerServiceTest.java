package com.example.alquileraudiovisual.services;

import com.example.alquileraudiovisual.application.ports.out.AlquilerRepository;
import com.example.alquileraudiovisual.application.ports.out.ClienteRepository;
import com.example.alquileraudiovisual.application.ports.out.EquipoRepository;
import com.example.alquileraudiovisual.application.services.AlquilerService;
import com.example.alquileraudiovisual.domain.enums.EstadoAlquiler;
import com.example.alquileraudiovisual.domain.exceptions.RecursoNoEncontradoException;
import com.example.alquileraudiovisual.domain.exceptions.ReglaDeNegocioException;
import com.example.alquileraudiovisual.domain.models.Alquiler;
import com.example.alquileraudiovisual.domain.models.Cliente;
import com.example.alquileraudiovisual.domain.models.Equipo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlquilerServiceTest {

    @Mock
    private AlquilerRepository alquilerRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private EquipoRepository equipoRepository;

    @InjectMocks
    private AlquilerService alquilerService;

    private Cliente clienteActivo;
    private Equipo equipoDisponible;
    private Alquiler alquilerEntrada;

    @BeforeEach
    void setUp() {
        clienteActivo = Cliente.builder()
                .id(1L)
                .nombre("Ana Gómez")
                .documento("1001")
                .activo(true)
                .build();

        equipoDisponible = Equipo.builder()
                .id(10L)
                .nombre("Cámara Sony FX3")
                .precioDia(new BigDecimal("150.00"))
                .estado("DISPONIBLE")
                .categoriaId(2L)
                .activo(true)
                .build();

        LocalDate inicio = LocalDate.now().plusDays(1);
        LocalDate fin = inicio.plusDays(3);

        alquilerEntrada = Alquiler.builder()
                .clienteId(1L)
                .equipoId(10L)
                .fechaInicio(inicio)
                .fechaFin(fin)
                .build();
    }

    @Test
    void crearAlquiler_datosValidos_calculaTotalYMarcaEquipoAlquilado() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteActivo));
        when(equipoRepository.findEquipoById(10L)).thenReturn(Optional.of(equipoDisponible));
        when(equipoRepository.save(any(Equipo.class))).thenAnswer(inv -> inv.getArgument(0));
        when(alquilerRepository.save(any(Alquiler.class))).thenAnswer(inv -> inv.getArgument(0));

        Alquiler creado = alquilerService.crearAlquiler(alquilerEntrada);

        assertThat(creado.getEstado()).isEqualTo(EstadoAlquiler.ACTIVO);
        assertThat(creado.getActivo()).isTrue();
        assertThat(creado.getTotal()).isEqualByComparingTo("450.00");
        assertThat(equipoDisponible.getEstado()).isEqualTo("ALQUILADO");
        verify(equipoRepository).save(equipoDisponible);
        verify(alquilerRepository).save(alquilerEntrada);
    }

    @Test
    void crearAlquiler_equipoNoDisponible_lanzaReglaDeNegocioException() {
        equipoDisponible.setEstado("ALQUILADO");
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteActivo));
        when(equipoRepository.findEquipoById(10L)).thenReturn(Optional.of(equipoDisponible));

        assertThatThrownBy(() -> alquilerService.crearAlquiler(alquilerEntrada))
                .isInstanceOf(ReglaDeNegocioException.class)
                .hasMessageContaining("no está disponible");

        verify(alquilerRepository, never()).save(any());
    }

    @Test
    void crearAlquiler_clienteInexistente_lanzaRecursoNoEncontradoException() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());
        alquilerEntrada.setClienteId(99L);

        assertThatThrownBy(() -> alquilerService.crearAlquiler(alquilerEntrada))
                .isInstanceOf(RecursoNoEncontradoException.class);

        verify(alquilerRepository, never()).save(any());
    }

    @Test
    void registrarDevolucion_alquilerActivo_liberaEquipoYMarcaDevuelto() {
        equipoDisponible.setEstado("ALQUILADO");
        Alquiler activo = Alquiler.builder()
                .id(5L)
                .clienteId(1L)
                .equipoId(10L)
                .fechaInicio(LocalDate.now().minusDays(2))
                .fechaFin(LocalDate.now())
                .total(new BigDecimal("300.00"))
                .estado(EstadoAlquiler.ACTIVO)
                .activo(true)
                .build();

        when(alquilerRepository.findAlquilerById(5L)).thenReturn(Optional.of(activo));
        when(equipoRepository.findEquipoById(10L)).thenReturn(Optional.of(equipoDisponible));
        when(equipoRepository.save(any(Equipo.class))).thenAnswer(inv -> inv.getArgument(0));
        when(alquilerRepository.save(any(Alquiler.class))).thenAnswer(inv -> inv.getArgument(0));

        Alquiler devuelto = alquilerService.registrarDevolucion(5L);

        assertThat(devuelto.getEstado()).isEqualTo(EstadoAlquiler.DEVUELTO);
        assertThat(devuelto.getFechaDevolucionReal()).isEqualTo(LocalDate.now());
        assertThat(equipoDisponible.getEstado()).isEqualTo("DISPONIBLE");
        verify(equipoRepository).save(equipoDisponible);
    }
}