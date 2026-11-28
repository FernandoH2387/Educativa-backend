package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.entrega_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface entrega_repository extends JpaRepository<entrega_model, Integer> {

    List<entrega_model> findByAlumno_IdAlumno(Integer idAlumno);

    List<entrega_model> findByActividad_IdActividad(Integer idActividad);

    long countByActividad_IdActividadAndAlumno_IdAlumno(Integer idActividad, Integer idAlumno);
}