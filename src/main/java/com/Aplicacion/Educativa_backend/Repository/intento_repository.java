package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.intento_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface intento_repository extends JpaRepository<intento_model, Integer> {
    // Contar cuántos intentos lleva un alumno en una actividad específica
    int countByActividadIdActividadAndAlumnoIdAlumno(Integer idActividad, Integer idAlumno);

    // Historial de intentos de un alumno en una actividad
    List<intento_model> findByActividadIdActividadAndAlumnoIdAlumno(Integer idActividad, Integer idAlumno);

    // Todos los intentos de una asignatura (útil para generar el Informe Pedagógico)
    List<intento_model> findByActividadContenidoAsignaturaIdAsignatura(Integer idAsignatura);
}