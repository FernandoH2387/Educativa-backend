package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.actividad_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface actividad_repository extends JpaRepository<actividad_model, Integer> {
    List<actividad_model> findByContenidoIdContenido(Integer idContenido);
    List<actividad_model> findByProfesorIdProfesor(Integer idProfesor);
}