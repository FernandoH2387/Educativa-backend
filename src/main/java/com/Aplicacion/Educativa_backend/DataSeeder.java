package com.Aplicacion.Educativa_backend;

import com.Aplicacion.Educativa_backend.Model.*;
import com.Aplicacion.Educativa_backend.Repository.*;
import com.Aplicacion.Educativa_backend.Service.usuario_service;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final usuario_repository usuarioRepo;
    private final usuario_service usuarioService;
    private final UTP_repository utpRepo;
    private final profesor_repository profesorRepo;
    private final alumno_repository alumnoRepo;
    private final asignatura_repository asignaturaRepo;
    private final inscripcion_repository inscripcionRepo;
    private final contenido_repository contenidoRepo;

    public DataSeeder(usuario_repository usuarioRepo, usuario_service usuarioService,
                      UTP_repository utpRepo, profesor_repository profesorRepo,
                      alumno_repository alumnoRepo, asignatura_repository asignaturaRepo,
                      inscripcion_repository inscripcionRepo, contenido_repository contenidoRepo) {
        this.usuarioRepo = usuarioRepo;
        this.usuarioService = usuarioService;
        this.utpRepo = utpRepo;
        this.profesorRepo = profesorRepo;
        this.alumnoRepo = alumnoRepo;
        this.asignaturaRepo = asignaturaRepo;
        this.inscripcionRepo = inscripcionRepo;
        this.contenidoRepo = contenidoRepo;
    }

    @Override
    public void run(String... args) {
        if (usuarioRepo.count() > 0) {
            return;
        }

        // 1. 1 UTP
        usuarioService.registrarUsuario("utp@colegio.cl", "123", usuario_model.Rol.UTP,
                "11.111.111-1", "Ana", "Rojas", "Jefa UTP");
        UTP_model utp = utpRepo.findAll().get(0);

        // 2. 3 Profesores
        usuarioService.registrarUsuario("profe1@colegio.cl", "123", usuario_model.Rol.Profesor,
                "22.222.222-1", "Carlos", "Soto", "Matemáticas");
        usuarioService.registrarUsuario("profe2@colegio.cl", "123", usuario_model.Rol.Profesor,
                "22.222.222-2", "Laura", "Méndez", "Historia");
        usuarioService.registrarUsuario("profe3@colegio.cl", "123", usuario_model.Rol.Profesor,
                "22.222.222-3", "Javier", "Pino", "Ciencias");

        profesor_model prof1 = profesorRepo.findAll().get(0);
        profesor_model prof2 = profesorRepo.findAll().get(1);
        profesor_model prof3 = profesorRepo.findAll().get(2);

        // 3. 3 Alumnos
        usuarioService.registrarUsuario("alumno1@colegio.cl", "123", usuario_model.Rol.Alumno,
                "33.333.333-1", "Diego", "Muñoz", "6to basico A");
        usuarioService.registrarUsuario("alumno2@colegio.cl", "123", usuario_model.Rol.Alumno,
                "33.333.333-2", "Sofía", "Castro", "6to basico A");
        usuarioService.registrarUsuario("alumno3@colegio.cl", "123", usuario_model.Rol.Alumno,
                "33.333.333-3", "Matías", "Vega", "6to basico B");

        alumno_model alum1 = alumnoRepo.findAll().get(0);
        alumno_model alum2 = alumnoRepo.findAll().get(1);
        alumno_model alum3 = alumnoRepo.findAll().get(2);

        // 4. Asignaturas
        asignatura_model mat = crearAsignatura("MAT-101", "Matemáticas", "Álgebra y Funciones", utp, prof1);
        asignatura_model hist = crearAsignatura("HIS-102", "Historia", "Historia Contemporánea", utp, prof2);
        asignatura_model cien = crearAsignatura("CIE-103", "Ciencias", "biologia y ciencias sociales", utp, prof3);

        // 5. Inscripciones de los alumnos
        for (alumno_model a : new alumno_model[]{alum1, alum2, alum3}) {
            inscribir(a, mat);
            inscribir(a, hist);
            inscribir(a, cien);
        }

        System.out.println("=== DATA SEEDER SIN ACTIVIDADES CARGADO ===");
    }

    private asignatura_model crearAsignatura(String cod, String nom, String desc, UTP_model utp, profesor_model prof) {
        asignatura_model a = new asignatura_model();
        a.setCodigo(cod);
        a.setNombre(nom);
        a.setDescripcion(desc);
        a.setUtp(utp);
        a.setProfesor(prof);
        return asignaturaRepo.save(a);
    }

    private void inscribir(alumno_model alum, asignatura_model asig) {
        inscripcion_model ins = new inscripcion_model();
        ins.setAlumno(alum);
        ins.setAsignatura(asig);
        inscripcionRepo.save(ins);
    }

    private contenido_model crearContenido(profesor_model prof, asignatura_model asig, UTP_model utp,
                                           String titulo, String desc, String tipo, String url,
                                           contenido_model.EstadoAutorizacion estado) {
        contenido_model c = new contenido_model();
        c.setProfesor(prof);
        c.setAsignatura(asig);
        c.setUtp(utp);
        c.setTitulo(titulo);
        c.setDescripcion(desc);
        c.setTipoArchivo(tipo);
        c.setUrlArchivo(url);
        c.setEstadoAutorizacion(estado);
        if (estado == contenido_model.EstadoAutorizacion.Autorizado) {
            c.setFechaAutorizacion(LocalDateTime.now());
        }
        return contenidoRepo.save(c);
    }
}