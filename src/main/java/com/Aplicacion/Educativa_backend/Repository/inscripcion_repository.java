package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.inscripcion_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface inscripcion_repository extends JpaRepository<inscripcion_model, Integer> {
    List<inscripcion_model> findByAlumnoIdAlumno(Integer idAlumno);
    List<inscripcion_model> findByAsignaturaIdAsignatura(Integer idAsignatura);
    Optional<inscripcion_model> findByAlumnoIdAlumnoAndAsignaturaIdAsignatura(Integer idAlumno, Integer idAsignatura);
}