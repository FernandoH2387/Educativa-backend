package com.Aplicacion.Educativa_backend;

import com.Aplicacion.Educativa_backend.Model.*;
import com.Aplicacion.Educativa_backend.Repository.*;
import com.Aplicacion.Educativa_backend.Service.usuario_service;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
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
    private final actividad_repository actividadRepo;
    private final entrega_repository entregaRepo;

    public DataSeeder(usuario_repository usuarioRepo, usuario_service usuarioService,
                      UTP_repository utpRepo, profesor_repository profesorRepo,
                      alumno_repository alumnoRepo, asignatura_repository asignaturaRepo,
                      inscripcion_repository inscripcionRepo, contenido_repository contenidoRepo,
                      actividad_repository actividadRepo, entrega_repository entregaRepo) {
        this.usuarioRepo = usuarioRepo;
        this.usuarioService = usuarioService;
        this.utpRepo = utpRepo;
        this.profesorRepo = profesorRepo;
        this.alumnoRepo = alumnoRepo;
        this.asignaturaRepo = asignaturaRepo;
        this.inscripcionRepo = inscripcionRepo;
        this.contenidoRepo = contenidoRepo;
        this.actividadRepo = actividadRepo;
        this.entregaRepo = entregaRepo;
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
                "33.333.333-1", "Diego", "Muñoz", "4to Medio A");
        usuarioService.registrarUsuario("alumno2@colegio.cl", "123", usuario_model.Rol.Alumno,
                "33.333.333-2", "Sofía", "Castro", "4to Medio A");
        usuarioService.registrarUsuario("alumno3@colegio.cl", "123", usuario_model.Rol.Alumno,
                "33.333.333-3", "Matías", "Vega", "4to Medio B");

        alumno_model alum1 = alumnoRepo.findAll().get(0);
        alumno_model alum2 = alumnoRepo.findAll().get(1);
        alumno_model alum3 = alumnoRepo.findAll().get(2);

        // 4. Asignaturas
        asignatura_model mat = crearAsignatura("MAT-101", "Matemáticas", "Álgebra y Funciones", utp, prof1);
        asignatura_model hist = crearAsignatura("HIS-102", "Historia", "Historia Contemporánea", utp, prof2);
        asignatura_model cien = crearAsignatura("CIE-103", "Ciencias", "Física y Química", utp, prof3);

        // 5. Inscripciones de los alumnos
        for (alumno_model a : new alumno_model[]{alum1, alum2, alum3}) {
            inscribir(a, mat);
            inscribir(a, hist);
            inscribir(a, cien);
        }

        // 6. Contenidos Autorizados (para Estudiantes) y Pendientes (para AutorizarContenido en UTP)
        contenido_model contMat = crearContenido(prof1, mat, utp, "Guía 1: Ecuaciones Cuadráticas",
                "Material teórico y ejercicios resueltos", "PDF", "https://colegio.cl/docs/ecuaciones.pdf",
                contenido_model.EstadoAutorizacion.Autorizado);

        contenido_model contCien = crearContenido(prof3, cien, utp, "Laboratorio 1: Cinemática",
                "Guía experimental de movimiento rectilíneo", "PDF", "https://colegio.cl/docs/cinematica.pdf",
                contenido_model.EstadoAutorizacion.Autorizado);

        // Contenidos PENDIENTES para que UTP los autorice o rechace en su Dashboard:
        crearContenido(prof2, hist, null, "Presentación: Revolución Industrial",
                "Diapositivas de historia contemporánea pendientes de validación UTP", "PPTX",
                "https://colegio.cl/docs/revolucion_industrial.pptx",
                contenido_model.EstadoAutorizacion.Pendiente);

        crearContenido(prof1, mat, null, "Taller Práctico: Funciones Logarítmicas",
                "Guía de ejercicios avanzados para 4to Medio", "PDF",
                "https://colegio.cl/docs/funciones_logaritmicas.pdf",
                contenido_model.EstadoAutorizacion.Pendiente);

        crearContenido(prof3, cien, null, "Cápsula Video: Leyes de Newton",
                "Explicación audiovisual de dinámica y fuerzas", "VIDEO",
                "https://colegio.cl/videos/leyes_newton.mp4",
                contenido_model.EstadoAutorizacion.Pendiente);

        // 7. Actividades para cada asignatura con límite de intentos definido
        actividad_model actMat = crearActividad(contMat, prof1, "Quiz Ecuaciones Cuadráticas",
                "Resuelve los 5 ejercicios propuestos", actividad_model.TipoActividad.Quiz, 2, "100.00");

        actividad_model actCien = crearActividad(contCien, prof3, "Informe Cinemática",
                "Sube los cálculos de velocidad y aceleración", actividad_model.TipoActividad.Tarea, 3, "100.00");

        // 8. Precargar intentos realizados por alumnos para visualizar contador de intentos
        // Alumno 1: lleva 1 de 2 intentos en Matemáticas (le queda 1 intento)
        registrarEntregaInicial(actMat, alum1, 1, "Respuesta intento 1: x1=3, x2=-2", "85.00", "Buen desarrollo");

        // Alumno 2: agotó 2 de 2 intentos en Matemáticas (0 intentos restantes)
        registrarEntregaInicial(actMat, alum2, 1, "Intento 1: x1=2", "50.00", "Revisar signos");
        registrarEntregaInicial(actMat, alum2, 2, "Intento 2: x1=3, x2=-2", "95.00", "Corregido");

        // Alumno 3: lleva 1 de 3 intentos en Ciencias
        registrarEntregaInicial(actCien, alum3, 1, "Avance informe laboratorio", null, null);

        System.out.println("=== DATA SEEDER CON ACTIVIDADES E INTENTOS CARGADO ===");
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

    private actividad_model crearActividad(contenido_model cont, profesor_model prof, String titulo,
                                           String inst, actividad_model.TipoActividad tipo, int maxIntentos, String pts) {
        actividad_model act = new actividad_model();
        act.setContenido(cont);
        act.setProfesor(prof);
        act.setTitulo(titulo);
        act.setInstrucciones(inst);
        act.setTipoActividad(tipo);
        act.setIntentosMaximos(maxIntentos);
        act.setPuntajeMaximo(new BigDecimal(pts));
        return actividadRepo.save(act);
    }

    private void registrarEntregaInicial(actividad_model act, alumno_model alum, int numIntento,
                                         String resp, String puntaje, String retro) {
        entrega_model e = new entrega_model();
        e.setActividad(act);
        e.setAlumno(alum);
        e.setNumeroIntento(numIntento);
        e.setContenidoRespuesta(resp);
        if (puntaje != null) {
            e.setPuntajeObtenido(new BigDecimal(puntaje));
            e.setRetroalimentacion(retro);
            e.setEstado(entrega_model.EstadoEntrega.Calificado);
        } else {
            e.setEstado(entrega_model.EstadoEntrega.Enviado);
        }
        entregaRepo.save(e);
    }
}