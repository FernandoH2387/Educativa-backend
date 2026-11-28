package com.Aplicacion.Educativa_backend.Service;

import com.Aplicacion.Educativa_backend.Model.*;
import com.Aplicacion.Educativa_backend.Repository.*;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class informe_service {

    private final informe_repository informeRepo;
    private final profesor_repository profesorRepo;
    private final asignatura_repository asignaturaRepo;
    private final intento_repository intentoRepo;

    public informe_service(informe_repository informeRepo, profesor_repository profesorRepo,
                           asignatura_repository asignaturaRepo, intento_repository intentoRepo) {
        this.informeRepo = informeRepo;
        this.profesorRepo = profesorRepo;
        this.asignaturaRepo = asignaturaRepo;
        this.intentoRepo = intentoRepo;
    }

    // Generar y consultar informe pedagógico calculando métricas reales
    public informe_model generarInforme(Integer idProfesor, Integer idAsignatura, String titulo, String periodo, String resumen) {
        profesor_model prof = profesorRepo.findById(idProfesor)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        asignatura_model asig = asignaturaRepo.findById(idAsignatura)
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada"));

        List<intento_model> intentos = intentoRepo.findByActividadContenidoAsignaturaIdAsignatura(idAsignatura);

        BigDecimal suma = BigDecimal.ZERO;
        int calificados = 0;
        int aprobados = 0;

        for (intento_model i : intentos) {
            if (i.getPuntajeObtenido() != null) {
                suma = suma.add(i.getPuntajeObtenido());
                calificados++;
                if (i.getPuntajeObtenido().compareTo(new BigDecimal("60.00")) >= 0) {
                    aprobados++;
                }
            }
        }

        BigDecimal promedio = calificados > 0
                ? suma.divide(new BigDecimal(calificados), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        BigDecimal porcentajeAprob = calificados > 0
                ? new BigDecimal(aprobados * 100).divide(new BigDecimal(calificados), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        informe_model informe = new informe_model();
        informe.setProfesor(prof);
        informe.setAsignatura(asig);
        informe.setTitulo(titulo);
        informe.setPeriodo(periodo);
        informe.setResumenDesempeno(resumen);
        informe.setPromedioGeneral(promedio);
        informe.setPorcentajeAprobacion(porcentajeAprob);
        informe.setValidado(false);

        return informeRepo.save(informe);
    }

    // Validar informe pedagógico
    public informe_model validarInforme(Integer idInforme) {
        informe_model informe = informeRepo.findById(idInforme)
                .orElseThrow(() -> new RuntimeException("Informe no encontrado"));
        informe.setValidado(true);
        informe.setFechaValidacion(LocalDateTime.now());
        return informeRepo.save(informe);
    }

    // Consultar informes de un profesor
    public List<informe_model> listarPorProfesor(Integer idProfesor) {
        return informeRepo.findByProfesorIdProfesor(idProfesor);
    }

    // Descargar informe en formato PDF (bytes)
    public byte[] generarPdfInforme(Integer idInforme) {
        informe_model informe = informeRepo.findById(idInforme)
                .orElseThrow(() -> new RuntimeException("Informe no encontrado"));

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document();
            PdfWriter.getInstance(document, out);
            document.open();

            document.add(new Paragraph("INFORME PEDAGÓGICO"));
            document.add(new Paragraph("Título: " + informe.getTitulo()));
            document.add(new Paragraph("Asignatura: " + informe.getAsignatura().getNombre()));
            document.add(new Paragraph("Docente: " + informe.getProfesor().getNombre() + " " + informe.getProfesor().getApellido()));
            document.add(new Paragraph("Periodo: " + informe.getPeriodo()));
            document.add(new Paragraph("Estado de Validación: " + (informe.getValidado() ? "VALIDADO" : "PENDIENTE")));
            document.add(new Paragraph("Promedio General: " + informe.getPromedioGeneral()));
            document.add(new Paragraph("Porcentaje de Aprobación: " + informe.getPorcentajeAprobacion() + "%"));
            document.add(new Paragraph("Resumen de Desempeño: " + informe.getResumenDesempeno()));

            document.close();
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error al generar PDF del informe", e);
        }
    }
}