package com.Aplicacion.Educativa_backend.Controller;

import com.Aplicacion.Educativa_backend.Model.UTP_model;
import com.Aplicacion.Educativa_backend.Model.contenido_model;
import com.Aplicacion.Educativa_backend.Repository.UTP_repository;
import com.Aplicacion.Educativa_backend.Repository.contenido_repository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/contenidos")
public class contenido_controller {

    private final contenido_repository contenidoRepo;
    private final UTP_repository utpRepo;

    public contenido_controller(contenido_repository contenidoRepo, UTP_repository utpRepo) {
        this.contenidoRepo = contenidoRepo;
        this.utpRepo = utpRepo;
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
}