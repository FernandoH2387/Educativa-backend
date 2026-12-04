package com.Aplicacion.Educativa_backend.Controller;

import com.Aplicacion.Educativa_backend.Model.actividad_model;
import com.Aplicacion.Educativa_backend.Model.intento_model;
import com.Aplicacion.Educativa_backend.Repository.actividad_repository;
import com.Aplicacion.Educativa_backend.Service.actividad_service;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/actividades")
public class actividad_controller {

    private final actividad_service actividadService;
    private final actividad_repository actividadRepo;

    public actividad_controller(actividad_service actividadService, actividad_repository actividadRepo) {
        this.actividadService = actividadService;
        this.actividadRepo = actividadRepo;
    }

    // Listar todas las actividades (usado por Docente y Alumno en Android)
    @GetMapping
    @PreAuthorize("hasAnyRole('Alumno', 'Profesor', 'UTP')")
    public ResponseEntity<List<actividad_model>> listarTodas() {
        return ResponseEntity.ok(actividadRepo.findAll());
    }

    // Docente: Crear actividad definiendo intentos máximos
    @PostMapping
    @PreAuthorize("hasRole('Profesor')")
    public ResponseEntity<actividad_model> crearActividad(@RequestBody Map<String, Object> body) {
        actividad_model creada = actividadService.crearActividad(
                Integer.valueOf(body.get("idContenido").toString()),
                Integer.valueOf(body.get("idProfesor").toString()),
                body.get("titulo").toString(),
                body.get("instrucciones").toString(),
                actividad_model.TipoActividad.valueOf(body.get("tipoActividad").toString()),
                Integer.valueOf(body.get("intentosMaximos").toString()),
                body.get("puntajeMaximo") != null ? new BigDecimal(body.get("puntajeMaximo").toString()) : null,
                body.get("fechaLimite") != null ? LocalDateTime.parse(body.get("fechaLimite").toString()) : null
        );
        return ResponseEntity.ok(creada);
    }

    // Docente: definirIntentoActividades (acepta ?intentosMaximos=3 desde Android)
    @PutMapping("/{idActividad}/intentos")
    @PreAuthorize("hasRole('Profesor')")
    public ResponseEntity<actividad_model> definirIntentos(
            @PathVariable Integer idActividad,
            @RequestParam Integer intentosMaximos) {
        return ResponseEntity.ok(actividadService.definirIntentosMaximos(idActividad, intentosMaximos));
    }

    // Estudiante: realizarActividades
    @PostMapping("/{idActividad}/realizar")
    @PreAuthorize("hasRole('Alumno')")
    public ResponseEntity<?> realizarActividad(
            @PathVariable Integer idActividad,
            @RequestBody Map<String, Object> body) {
        try {
            intento_model intento = actividadService.registrarIntentoAlumno(
                    idActividad,
                    Integer.valueOf(body.get("idAlumno").toString()),
                    body.get("respuesta") != null ? body.get("respuesta").toString() : null,
                    body.get("archivoUrl") != null ? body.get("archivoUrl").toString() : null,
                    body.get("puntajeObtenido") != null ? new BigDecimal(body.get("puntajeObtenido").toString()) : null
            );
            return ResponseEntity.ok(intento);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Listar actividades de un contenido
    @GetMapping("/contenido/{idContenido}")
    @PreAuthorize("hasAnyRole('Alumno', 'Profesor', 'UTP')")
    public ResponseEntity<List<actividad_model>> listarPorContenido(@PathVariable Integer idContenido) {
        return ResponseEntity.ok(actividadService.listarPorContenido(idContenido));
    }

    // Listar intentos de un alumno (incluye puntajeObtenido y estado)
    @GetMapping("/intentos/alumno/{idAlumno}")
    @PreAuthorize("hasAnyRole('Alumno', 'Profesor', 'UTP')")
    public ResponseEntity<List<intento_model>> listarIntentosPorAlumno(@PathVariable Integer idAlumno) {
        return ResponseEntity.ok(actividadService.listarIntentosPorAlumno(idAlumno));
    }
}