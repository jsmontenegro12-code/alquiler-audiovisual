package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.controllers;

import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.UsuarioEntity;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories.UsuarioJpaRepository;
import com.example.alquileraudiovisual.infrastructure.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final JwtUtil jwtUtil;

    public AuthController(UsuarioJpaRepository usuarioJpaRepository, JwtUtil jwtUtil) {
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody UsuarioEntity usuario) {
        if (usuarioJpaRepository.existsByUsername(usuario.getUsername())) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "El usuario ya existe"));
        }
        UsuarioEntity nuevo = usuarioJpaRepository.save(usuario);
        return ResponseEntity.ok(nuevo);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String username = credenciales.get("username");
        String tokenReal = jwtUtil.generateToken(username);
        return ResponseEntity.ok(Map.of("mensaje", "Login exitoso", "token", tokenReal));
    }
}