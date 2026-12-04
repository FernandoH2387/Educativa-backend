package com.Aplicacion.Educativa_backend.Service;

import com.Aplicacion.Educativa_backend.Model.*;
import com.Aplicacion.Educativa_backend.Repository.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class actividad_service {

    private final actividad_repository actividadRepo;
    private final intento_repository intentoRepo;
    private final contenido_repository contenidoRepo;
    private final profesor_repository profesorRepo;
    private final alumno_repository alumnoRepo;

    public actividad_service(actividad_repository actividadRepo, intento_repository intentoRepo,
                             contenido_repository contenidoRepo, profesor_repository profesorRepo,
                             alumno_repository alumnoRepo) {
        this.actividadRepo = actividadRepo;
        this.intentoRepo = intentoRepo;
        this.contenidoRepo = contenidoRepo;
        this.profesorRepo = profesorRepo;
        this.alumnoRepo = alumnoRepo;
    }

    // Docente: Crear actividad y definir intentos máximos
    public actividad_model crearActividad(Integer idContenido, Integer idProfesor, String titulo,
                                          String instrucciones, actividad_model.TipoActividad tipo,
                                          Integer intentosMaximos, BigDecimal puntajeMaximo, LocalDateTime fechaLimite) {
        contenido_model cont = contenidoRepo.findById(idContenido)
                .orElseThrow(() -> new RuntimeException("Contenido no encontrado"));
        profesor_model prof = profesorRepo.findById(idProfesor)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));

        actividad_model act = new actividad_model();
        act.setContenido(cont);
        act.setProfesor(prof);
        act.setTitulo(titulo);
        act.setInstrucciones(instrucciones);
        act.setTipoActividad(tipo);
        act.setIntentosMaximos(intentosMaximos != null && intentosMaximos > 0 ? intentosMaximos : 1);
        act.setPuntajeMaximo(puntajeMaximo != null ? puntajeMaximo : new BigDecimal("100.00"));
        act.setFechaLimite(fechaLimite);

        return actividadRepo.save(act);
    }

    // Docente: Actualizar límite de intentos (definirIntentoActividades)
    public actividad_model definirIntentosMaximos(Integer idActividad, Integer nuevosIntentosMaximos) {
        actividad_model act = actividadRepo.findById(idActividad)
                .orElseThrow(() -> new RuntimeException("Actividad no encontrada"));
        act.setIntentosMaximos(nuevosIntentosMaximos);
        return actividadRepo.save(act);
    }

    // Estudiante: realizarActividades (valida que no supere intentos_maximos para cualquier alumno)
    public intento_model registrarIntentoAlumno(Integer idActividad, Integer idAlumno,
                                                String respuesta, String archivoUrl, BigDecimal puntajeObtenido) {
        actividad_model act = actividadRepo.findById(idActividad)
                .orElseThrow(() -> new RuntimeException("Actividad no encontrada"));

        alumno_model alum = alumnoRepo.findById(idAlumno)
                .or(() -> alumnoRepo.findByUsuarioIdUsuario(idAlumno))
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado para id/usuario: " + idAlumno));

        if (act.getEstado() == actividad_model.EstadoActividad.Cerrada) {
            throw new RuntimeException("La actividad está cerrada");
        }

        Integer idAlumnoReal = alum.getIdAlumno();
        int intentosRealizados = intentoRepo.countByActividadIdActividadAndAlumnoIdAlumno(idActividad, idAlumnoReal);
        if (intentosRealizados >= act.getIntentosMaximos()) {
            throw new RuntimeException("Has alcanzado el límite máximo de intentos (" + act.getIntentosMaximos() + ")");
        }

        intento_model intento = new intento_model();
        intento.setActividad(act);
        intento.setAlumno(alum);
        intento.setNumeroIntento(intentosRealizados + 1);
        intento.setRespuestaEstudiante(respuesta);
        intento.setArchivoEntregaUrl(archivoUrl);
        intento.setPuntajeObtenido(puntajeObtenido);
        intento.setEstado(puntajeObtenido != null
                ? intento_model.EstadoIntento.Calificado
                : intento_model.EstadoIntento.Completado);

        return intentoRepo.save(intento);
    }

    public List<actividad_model> listarPorContenido(Integer idContenido) {
        return actividadRepo.findByContenidoIdContenido(idContenido);
    }

    public List<intento_model> listarIntentosPorAlumno(Integer idAlumno) {
        alumno_model alum = alumnoRepo.findById(idAlumno)
                .or(() -> alumnoRepo.findByUsuarioIdUsuario(idAlumno))
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado para id/usuario: " + idAlumno));
        return intentoRepo.findByAlumno_IdAlumno(alum.getIdAlumno());
    }
}