package com.Aplicacion.Educativa_backend.Controller;

import com.Aplicacion.Educativa_backend.Model.UTP_model;
import com.Aplicacion.Educativa_backend.Model.asignatura_model;
import com.Aplicacion.Educativa_backend.Model.contenido_model;
import com.Aplicacion.Educativa_backend.Model.profesor_model;
import com.Aplicacion.Educativa_backend.Repository.UTP_repository;
import com.Aplicacion.Educativa_backend.Repository.asignatura_repository;
import com.Aplicacion.Educativa_backend.Repository.contenido_repository;
import com.Aplicacion.Educativa_backend.Repository.profesor_repository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contenidos")
public class contenido_controller {

    private final contenido_repository contenidoRepo;
    private final UTP_repository utpRepo;
    private final asignatura_repository asignaturaRepo;
    private final profesor_repository profesorRepo;

    public contenido_controller(
            contenido_repository contenidoRepo,
            UTP_repository utpRepo,
            asignatura_repository asignaturaRepo,
            profesor_repository profesorRepo
    ) {
        this.contenidoRepo = contenidoRepo;
        this.utpRepo = utpRepo;
        this.asignaturaRepo = asignaturaRepo;
        this.profesorRepo = profesorRepo;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('Profesor', 'UTP')")
    public ResponseEntity<List<contenido_model>> listarTodos() {
        return ResponseEntity.ok(contenidoRepo.findAll());
    }

    @GetMapping("/pendientes")
    @PreAuthorize("hasRole('UTP')")
    public ResponseEntity<List<contenido_model>> listarPendientes() {
        return ResponseEntity.ok(
                contenidoRepo.findByEstadoAutorizacion(contenido_model.EstadoAutorizacion.Pendiente)
        );
    }

    @GetMapping("/autorizados")
    @PreAuthorize("hasAnyRole('Alumno', 'Profesor', 'UTP')")
    public ResponseEntity<List<contenido_model>> listarAutorizados() {
        return ResponseEntity.ok(
                contenidoRepo.findByEstadoAutorizacion(contenido_model.EstadoAutorizacion.Autorizado)
        );
    }

    @PutMapping("/{id}/autorizar")
    @PreAuthorize("hasRole('UTP')")
    public ResponseEntity<contenido_model> autorizarContenido(
            @PathVariable Integer id,
            @RequestParam(required = false) Integer idUtp,
            @RequestParam String estado) {

        return contenidoRepo.findById(id).map(contenido -> {
            UTP_model utp = null;
            if (idUtp != null) {
                utp = utpRepo.findById(idUtp).orElse(null);
            }
            if (utp == null && !utpRepo.findAll().isEmpty()) {
                utp = utpRepo.findAll().get(0);
            }

            contenido.setUtp(utp);
            contenido.setEstadoAutorizacion(contenido_model.EstadoAutorizacion.valueOf(estado));
            contenido.setFechaAutorizacion(LocalDateTime.now());

            return ResponseEntity.ok(contenidoRepo.save(contenido));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('Profesor')")
    public ResponseEntity<?> crearContenido(@RequestBody Map<String, Object> body) {
        Integer idAsignatura = body.get("idAsignatura") instanceof Number n ? n.intValue() : null;
        if (idAsignatura == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "idAsignatura es obligatorio"));
        }

        asignatura_model asignatura = asignaturaRepo.findById(idAsignatura).orElse(null);
        if (asignatura == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "No existe asignatura con ID: " + idAsignatura));
        }

        Integer idProfesor = body.get("idProfesor") instanceof Number n ? n.intValue() : null;
        profesor_model profesor = null;
        if (idProfesor != null) {
            profesor = profesorRepo.findById(idProfesor).orElse(null);
            if (profesor == null) {
                profesor = profesorRepo.findAll().stream()
                        .filter(p -> p.getUsuario() != null && idProfesor.equals(p.getUsuario().getIdUsuario()))
                        .findFirst()
                        .orElse(null);
            }
        }
        if (profesor == null && asignatura.getProfesor() != null) {
            profesor = asignatura.getProfesor();
        }
        if (profesor == null && !profesorRepo.findAll().isEmpty()) {
            profesor = profesorRepo.findAll().get(0);
        }
        if (profesor == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "No se encontró un profesor válido para asociar"));
        }

        String titulo = String.valueOf(body.getOrDefault("titulo", "")).trim();
        String urlArchivo = String.valueOf(body.getOrDefault("urlArchivo", "")).trim();
        if (titulo.isEmpty() || urlArchivo.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "titulo y urlArchivo son obligatorios"));
        }

        contenido_model nuevo = new contenido_model();
        nuevo.setAsignatura(asignatura);
        nuevo.setProfesor(profesor);
        nuevo.setTitulo(titulo);
        nuevo.setDescripcion(String.valueOf(body.getOrDefault("descripcion", "")));
        nuevo.setTipoArchivo(String.valueOf(body.getOrDefault("tipoArchivo", "PDF")));
        nuevo.setUrlArchivo(urlArchivo);
        nuevo.setEstadoAutorizacion(contenido_model.EstadoAutorizacion.Pendiente);
        nuevo.setFechaCreacion(LocalDateTime.now());

        contenido_model guardado = contenidoRepo.save(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }
}