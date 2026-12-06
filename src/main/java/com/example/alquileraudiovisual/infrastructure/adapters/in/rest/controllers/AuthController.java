package com.example.alquileraudiovisual.infrastructure.adapters.in.rest.controllers;

import com.example.alquileraudiovisual.domain.exceptions.ReglaDeNegocioException;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.entities.UsuarioEntity;
import com.example.alquileraudiovisual.infrastructure.adapters.out.persistence.repositories.UsuarioJpaRepository;
import com.example.alquileraudiovisual.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody UsuarioEntity usuario) {
        if (usuarioJpaRepository.existsByUsername(usuario.getUsername())) {
            throw new ReglaDeNegocioException("El usuario ya existe");
        }
        if (usuario.getEmail() != null && usuarioJpaRepository.existsByEmail(usuario.getEmail())) {
            throw new ReglaDeNegocioException("El correo ya está registrado");
        }

        String rolNormalizado = (usuario.getRol() == null || usuario.getRol().isBlank())
                ? "ROLE_CLIENTE"
                : (usuario.getRol().startsWith("ROLE_") ? usuario.getRol() : "ROLE_" + usuario.getRol());

        UsuarioEntity nuevo = UsuarioEntity.builder()
                .username(usuario.getUsername())
                .password(passwordEncoder.encode(usuario.getPassword()))
                .email(usuario.getEmail())
                .rol(rolNormalizado)
                .build();

        UsuarioEntity guardado = usuarioJpaRepository.save(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", guardado.getId(),
                "username", guardado.getUsername(),
                "email", guardado.getEmail(),
                "rol", guardado.getRol()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String username = credenciales.get("username");
        String password = credenciales.get("password");

        UsuarioEntity usuario = usuarioJpaRepository.findByUsername(username)
                .orElseThrow(() -> new ReglaDeNegocioException("Credenciales inválidas"));

        if (password == null || !passwordEncoder.matches(password, usuario.getPassword())) {
            throw new ReglaDeNegocioException("Credenciales inválidas");
        }

        String tokenReal = jwtUtil.generateToken(usuario.getUsername(), usuario.getRol());
        return ResponseEntity.ok(Map.of(
                "mensaje", "Login exitoso",
                "rol", usuario.getRol(),
                "token", tokenReal
        ));
    }
}