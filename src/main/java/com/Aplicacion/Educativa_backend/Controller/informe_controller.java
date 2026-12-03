package com.Aplicacion.Educativa_backend.Controller;

import com.Aplicacion.Educativa_backend.Model.informe_model;
import com.Aplicacion.Educativa_backend.Service.informe_service;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/informes")
public class informe_controller {

    private final informe_service informeService;

    public informe_controller(informe_service informeService) {
        this.informeService = informeService;
    }

    // Docente: Generar informe pedagógico
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_PROFESOR', 'ROLE_Profesor', 'ROLE_profesor', 'PROFESOR', 'Profesor', 'profesor')")
    public ResponseEntity<informe_model> generarInforme(@RequestBody Map<String, Object> body) {
        informe_model informe = informeService.generarInforme(
                Integer.valueOf(body.get("idProfesor").toString()),
                Integer.valueOf(body.get("idAsignatura").toString()),
                body.get("titulo").toString(),
                body.get("periodo").toString(),
                body.get("resumen").toString()
        );
        return ResponseEntity.ok(informe);
    }

    // Docente: Consultar informes
    @GetMapping("/profesor/{idProfesor}")
    @PreAuthorize("hasAnyAuthority('ROLE_PROFESOR', 'ROLE_Profesor', 'ROLE_profesor', 'PROFESOR', 'Profesor', 'profesor')")
    public ResponseEntity<List<informe_model>> consultarInformes(@PathVariable Integer idProfesor) {
        return ResponseEntity.ok(informeService.listarPorProfesor(idProfesor));
    }

    // Docente: Validar informe pedagógico
    @PutMapping("/{idInforme}/validar")
    @PreAuthorize("hasAnyAuthority('ROLE_PROFESOR', 'ROLE_Profesor', 'ROLE_profesor', 'PROFESOR', 'Profesor', 'profesor')")
    public ResponseEntity<informe_model> validarInforme(@PathVariable Integer idInforme) {
        return ResponseEntity.ok(informeService.validarInforme(idInforme));
    }

    // Docente: Descargar informe en PDF
    @GetMapping("/{idInforme}/descargar")
    @PreAuthorize("hasAnyAuthority('ROLE_PROFESOR', 'ROLE_Profesor', 'ROLE_profesor', 'PROFESOR', 'Profesor', 'profesor')")
    public ResponseEntity<byte[]> descargarInformePdf(@PathVariable Integer idInforme) {
        byte[] pdfBytes = informeService.generarPdfInforme(idInforme);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=informe_pedagogico_" + idInforme + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}