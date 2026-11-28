package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.asignatura_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface asignatura_repository extends JpaRepository<asignatura_model, Integer> {
    List<asignatura_model> findByProfesorIdProfesor(Integer idProfesor);
    List<asignatura_model> findByUtpIdUtp(Integer idUtp);
}