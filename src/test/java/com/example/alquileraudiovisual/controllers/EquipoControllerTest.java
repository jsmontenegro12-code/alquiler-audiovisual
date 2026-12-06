package com.example.alquileraudiovisual.controllers;

import com.example.alquileraudiovisual.application.ports.in.EquipoUseCase;
import com.example.alquileraudiovisual.domain.models.Equipo;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.controllers.EquipoController;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.dto.EquipoResponse;
import com.example.alquileraudiovisual.infrastructure.adapters.in.rest.mappers.EquipoMapper;
import com.example.alquileraudiovisual.infrastructure.security.JwtAuthenticationFilter;
import com.example.alquileraudiovisual.infrastructure.security.JwtUtil;
import com.example.alquileraudiovisual.infrastructure.security.SecurityConfig;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EquipoController.class)
@Import(SecurityConfig.class)
class EquipoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EquipoUseCase equipoUseCase;

    @MockitoBean
    private EquipoMapper equipoMapper;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockitoBean
    private CacheManager cacheManager;

    @BeforeEach
    void setUpFilter() throws Exception {
        doAnswer(invocation -> {
            HttpServletRequest req = invocation.getArgument(0);
            HttpServletResponse res = invocation.getArgument(1);
            FilterChain chain = invocation.getArgument(2);
            chain.doFilter(req, res);
            return null;
        }).when(jwtAuthenticationFilter).doFilter(any(), any(), any());
    }

    @Test
    @WithMockUser(roles = "CLIENTE")
    void listarEquipos_conRolCliente_retorna200() throws Exception {
        Equipo equipo = Equipo.builder()
                .id(1L)
                .nombre("Cámara Sony FX3")
                .precioDia(new BigDecimal("150.00"))
                .estado("DISPONIBLE")
                .activo(true)
                .build();

        EquipoResponse response = new EquipoResponse();
        response.setId(1L);
        response.setNombre("Cámara Sony FX3");
        response.setPrecioDia(new BigDecimal("150.00"));
        response.setEstado("DISPONIBLE");
        response.setActivo(true);

        when(equipoUseCase.obtenerEquiposActivos()).thenReturn(List.of(equipo));
        when(equipoMapper.toResponseList(List.of(equipo))).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/equipos")
                        .with(user("cliente").roles("CLIENTE")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Cámara Sony FX3"));
    }

    @Test
    @WithMockUser(roles = "CLIENTE")
    void crearEquipo_conRolCliente_retorna403() throws Exception {
        String body = """
                {
                  "nombre": "Luz Aputure 600d",
                  "marca": "Aputure",
                  "modelo": "600d Pro",
                  "numeroSerie": "SER-9001",
                  "precioDia": 120.00,
                  "categoriaId": 2
                }
                """;

        mockMvc.perform(post("/api/v1/equipos")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void crearEquipo_conRolAdmin_retorna201() throws Exception {
        Equipo creado = Equipo.builder()
                .id(2L)
                .nombre("Luz Aputure 600d")
                .marca("Aputure")
                .modelo("600d Pro")
                .numeroSerie("SER-9001")
                .precioDia(new BigDecimal("120.00"))
                .estado("DISPONIBLE")
                .categoriaId(2L)
                .activo(true)
                .build();

        EquipoResponse response = new EquipoResponse();
        response.setId(2L);
        response.setNombre("Luz Aputure 600d");
        response.setEstado("DISPONIBLE");
        response.setActivo(true);

        when(equipoMapper.toDomain(any())).thenReturn(creado);
        when(equipoUseCase.crearEquipo(any())).thenReturn(creado);
        when(equipoMapper.toResponse(creado)).thenReturn(response);

        String body = """
                {
                  "nombre": "Luz Aputure 600d",
                  "marca": "Aputure",
                  "modelo": "600d Pro",
                  "numeroSerie": "SER-9001",
                  "precioDia": 120.00,
                  "categoriaId": 2
                }
                """;

        mockMvc.perform(post("/api/v1/equipos")
                        .with(csrf())
                        .with(user("admin").roles("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2));
    }
}