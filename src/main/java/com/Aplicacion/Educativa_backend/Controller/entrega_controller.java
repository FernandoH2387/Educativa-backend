package com.Aplicacion.Educativa_backend.Controller;

import com.Aplicacion.Educativa_backend.Model.actividad_model;
import com.Aplicacion.Educativa_backend.Model.alumno_model;
import com.Aplicacion.Educativa_backend.Model.entrega_model;
import com.Aplicacion.Educativa_backend.Repository.actividad_repository;
import com.Aplicacion.Educativa_backend.Repository.alumno_repository;
import com.Aplicacion.Educativa_backend.Repository.entrega_repository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/entregas")
public class entrega_controller {

    private final entrega_repository entregaRepo;
    private final actividad_repository actividadRepo;
    private final alumno_repository alumnoRepo;

    public entrega_controller(entrega_repository entregaRepo,
                              actividad_repository actividadRepo,
                              alumno_repository alumnoRepo) {
        this.entregaRepo = entregaRepo;
        this.actividadRepo = actividadRepo;
        this.alumnoRepo = alumnoRepo;
    }

    @GetMapping
    public List<entrega_model> listarTodas() {
        return entregaRepo.findAll();
    }

    @GetMapping("/alumno/{idAlumno}")
    public List<entrega_model> listarPorAlumno(@PathVariable Integer idAlumno) {
        return entregaRepo.findByAlumno_IdAlumno(idAlumno);
    }

    @PostMapping
    public ResponseEntity<?> registrarEntrega(@RequestBody Map<String, Object> body) {
        Integer idActividad = ((Number) body.get("idActividad")).intValue();
        Integer idAlumno = ((Number) body.get("idAlumno")).intValue();
        String respuesta = (String) body.getOrDefault("contenidoRespuesta", "");
        String urlArchivo = (String) body.getOrDefault("urlArchivoEntrega", "");

        actividad_model actividad = actividadRepo.findById(idActividad)
                .orElseThrow(() -> new RuntimeException("Actividad no encontrada"));
        alumno_model alumno = alumnoRepo.findById(idAlumno)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));

        long intentosRealizados = entregaRepo.countByActividad_IdActividadAndAlumno_IdAlumno(idActividad, idAlumno);
        if (intentosRealizados >= actividad.getIntentosMaximos()) {
            return ResponseEntity.badRequest()
                    .body("Has alcanzado el límite máximo de " + actividad.getIntentosMaximos() + " intentos para esta actividad.");
        }

        entrega_model nueva = new entrega_model();
        nueva.setActividad(actividad);
        nueva.setAlumno(alumno);
        nueva.setNumeroIntento((int) intentosRealizados + 1);
        nueva.setContenidoRespuesta(respuesta);
        nueva.setUrlArchivoEntrega(urlArchivo);
        nueva.setEstado(entrega_model.EstadoEntrega.Enviado);
        nueva.setFechaEntrega(LocalDateTime.now());

        return ResponseEntity.ok(entregaRepo.save(nueva));
    }

    @PutMapping("/{id}/calificar")
    public ResponseEntity<entrega_model> calificarEntrega(@PathVariable Integer id,
                                                          @RequestBody Map<String, Object> body) {
        return entregaRepo.findById(id).map(entrega -> {
            if (body.get("puntaje") != null) {
                entrega.setPuntajeObtenido(new BigDecimal(body.get("puntaje").toString()));
            }
            if (body.get("retroalimentacion") != null) {
                entrega.setRetroalimentacion(body.get("retroalimentacion").toString());
            }
            entrega.setEstado(entrega_model.EstadoEntrega.Calificado);
            return ResponseEntity.ok(entregaRepo.save(entrega));
        }).orElse(ResponseEntity.notFound().build());
    }
}