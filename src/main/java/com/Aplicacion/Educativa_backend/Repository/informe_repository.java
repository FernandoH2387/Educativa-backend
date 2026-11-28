package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.informe_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface informe_repository extends JpaRepository<informe_model, Integer> {
    List<informe_model> findByProfesorIdProfesor(Integer idProfesor);
    List<informe_model> findByAsignaturaIdAsignatura(Integer idAsignatura);
}