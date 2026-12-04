package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.intento_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface intento_repository extends JpaRepository<intento_model, Integer> {
    int countByActividadIdActividadAndAlumnoIdAlumno(Integer idActividad, Integer idAlumno);

    List<intento_model> findByActividadIdActividadAndAlumnoIdAlumno(Integer idActividad, Integer idAlumno);

    List<intento_model> findByActividadContenidoAsignaturaIdAsignatura(Integer idAsignatura);

    List<intento_model> findByAlumno_IdAlumno(Integer idAlumno);
}