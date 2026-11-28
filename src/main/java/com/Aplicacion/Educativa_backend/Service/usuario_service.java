package com.Aplicacion.Educativa_backend.Service;

import com.Aplicacion.Educativa_backend.Model.*;
import com.Aplicacion.Educativa_backend.Repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class usuario_service {

    private final usuario_repository usuarioRepo;
    private final UTP_repository utpRepo;
    private final profesor_repository profesorRepo;
    private final alumno_repository alumnoRepo;
    private final PasswordEncoder passwordEncoder;

    public usuario_service(usuario_repository usuarioRepo, UTP_repository utpRepo,
                           profesor_repository profesorRepo, alumno_repository alumnoRepo,
                           PasswordEncoder passwordEncoder) {
        this.usuarioRepo = usuarioRepo;
        this.utpRepo = utpRepo;
        this.profesorRepo = profesorRepo;
        this.alumnoRepo = alumnoRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public usuario_model registrarUsuario(String correo, String passwordPlano, usuario_model.Rol rol,
                                          String rut, String nombre, String apellido, String extra) {
        if (usuarioRepo.existsByCorreo(correo)) {
            throw new RuntimeException("El correo ya está registrado");
        }

        usuario_model user = new usuario_model();
        user.setCorreo(correo);
        user.setPasswordHash(passwordEncoder.encode(passwordPlano));
        user.setRol(rol);
        usuario_model guardado = usuarioRepo.save(user);

        if (rol == usuario_model.Rol.UTP) {
            UTP_model utp = new UTP_model();
            utp.setUsuario(guardado);
            utp.setRut(rut);
            utp.setNombre(nombre);
            utp.setApellido(apellido);
            utp.setCargo(extra != null ? extra : "Jefe UTP");
            utpRepo.save(utp);
        } else if (rol == usuario_model.Rol.Profesor) {
            profesor_model prof = new profesor_model();
            prof.setUsuario(guardado);
            prof.setRut(rut);
            prof.setNombre(nombre);
            prof.setApellido(apellido);
            prof.setEspecialidad(extra);
            profesorRepo.save(prof);
        } else if (rol == usuario_model.Rol.Alumno) {
            alumno_model alum = new alumno_model();
            alum.setUsuario(guardado);
            alum.setRut(rut);
            alum.setNombre(nombre);
            alum.setApellido(apellido);
            alum.setCurso(extra != null ? extra : "Sin curso");
            alumnoRepo.save(alum);
        }
        return guardado;
    }

    public Optional<usuario_model> validarCredenciales(String correo, String passwordPlano) {
        Optional<usuario_model> userOpt = usuarioRepo.findByCorreo(correo);
        if (userOpt.isPresent()) {
            usuario_model user = userOpt.get();
            if (user.getEstado() == usuario_model.Estado.Activo &&
                    passwordEncoder.matches(passwordPlano, user.getPasswordHash())) {
                user.setUltimoAcceso(LocalDateTime.now());
                usuarioRepo.save(user);
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
}