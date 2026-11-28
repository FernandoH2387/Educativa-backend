package com.Aplicacion.Educativa_backend.Service;

import com.Aplicacion.Educativa_backend.Model.*;
import com.Aplicacion.Educativa_backend.Repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class contenido_service {

    private final contenido_repository contenidoRepo;
    private final profesor_repository profesorRepo;
    private final asignatura_repository asignaturaRepo;
    private final UTP_repository utpRepo;

    public contenido_service(contenido_repository contenidoRepo, profesor_repository profesorRepo,
                             asignatura_repository asignaturaRepo, UTP_repository utpRepo) {
        this.contenidoRepo = contenidoRepo;
        this.profesorRepo = profesorRepo;
        this.asignaturaRepo = asignaturaRepo;
        this.utpRepo = utpRepo;
    }

    // Docente: CrearContenido (queda en estado Pendiente)
    public contenido_model crearContenido(Integer idProfesor, Integer idAsignatura, String titulo,
                                          String descripcion, String tipoArchivo, String urlArchivo) {
        profesor_model prof = profesorRepo.findById(idProfesor)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        asignatura_model asig = asignaturaRepo.findById(idAsignatura)
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada"));

        contenido_model contenido = new contenido_model();
        contenido.setProfesor(prof);
        contenido.setAsignatura(asig);
        contenido.setTitulo(titulo);
        contenido.setDescripcion(descripcion);
        contenido.setTipoArchivo(tipoArchivo);
        contenido.setUrlArchivo(urlArchivo);
        contenido.setEstadoAutorizacion(contenido_model.EstadoAutorizacion.Pendiente);

        return contenidoRepo.save(contenido);
    }

    // UTP: AutorizarContenido (o rechazar)
    public contenido_model autorizarContenido(Integer idContenido, Integer idUtp, boolean aprobado, String observacion) {
        contenido_model contenido = contenidoRepo.findById(idContenido)
                .orElseThrow(() -> new RuntimeException("Contenido no encontrado"));
        UTP_model utp = utpRepo.findById(idUtp)
                .orElseThrow(() -> new RuntimeException("Usuario UTP no encontrado"));

        contenido.setUtp(utp);
        contenido.setFechaAutorizacion(LocalDateTime.now());
        contenido.setObservacionUtp(observacion);
        contenido.setEstadoAutorizacion(aprobado
                ? contenido_model.EstadoAutorizacion.Autorizado
                : contenido_model.EstadoAutorizacion.Rechazado);

        return contenidoRepo.save(contenido);
    }

    // UTP: Listar pendientes
    public List<contenido_model> listarPendientes() {
        return contenidoRepo.findByEstadoAutorizacion(contenido_model.EstadoAutorizacion.Pendiente);
    }

    // Estudiante: VerContenido (solo autorizados)
    public List<contenido_model> listarAutorizadosPorAsignatura(Integer idAsignatura) {
        return contenidoRepo.findByAsignaturaIdAsignaturaAndEstadoAutorizacion(
                idAsignatura, contenido_model.EstadoAutorizacion.Autorizado);
    }
}