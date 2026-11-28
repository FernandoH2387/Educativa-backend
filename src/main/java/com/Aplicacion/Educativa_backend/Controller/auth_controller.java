package com.Aplicacion.Educativa_backend.Controller;

import com.Aplicacion.Educativa_backend.Model.usuario_model;
import com.Aplicacion.Educativa_backend.Security.JwtUtil;
import com.Aplicacion.Educativa_backend.Service.usuario_service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class auth_controller {

    private final usuario_service usuarioService;
    private final JwtUtil jwtUtil;

    public auth_controller(usuario_service usuarioService, JwtUtil jwtUtil) {
        this.usuarioService = usuarioService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody Map<String, String> body) {
        try {
            usuario_model nuevo = usuarioService.registrarUsuario(
                    body.get("correo"),
                    body.get("password"),
                    usuario_model.Rol.valueOf(body.get("rol")), // UTP, Profesor o Alumno
                    body.get("rut"),
                    body.get("nombre"),
                    body.get("apellido"),
                    body.get("extra") // cargo, especialidad o curso
            );
            return ResponseEntity.ok(Map.of(
                    "mensaje", "Usuario registrado correctamente",
                    "idUsuario", nuevo.getIdUsuario(),
                    "rol", nuevo.getRol()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        Optional<usuario_model> userOpt = usuarioService.validarCredenciales(
                body.get("correo"),
                body.get("password")
        );

        if (userOpt.isPresent()) {
            usuario_model user = userOpt.get();
            String token = jwtUtil.generarToken(user.getIdUsuario(), user.getCorreo(), user.getRol().name());
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "idUsuario", user.getIdUsuario(),
                    "correo", user.getCorreo(),
                    "rol", user.getRol().name()
            ));
        }
        return ResponseEntity.status(401).body(Map.of("error", "Credenciales inválidas o usuario inactivo"));
    }
}