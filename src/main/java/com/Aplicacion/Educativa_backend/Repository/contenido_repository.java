package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.contenido_model;
import com.Aplicacion.Educativa_backend.Model.contenido_model.EstadoAutorizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface contenido_repository extends JpaRepository<contenido_model, Integer> {
    // Para UTP: listar contenidos pendientes de autorización
    List<contenido_model> findByEstadoAutorizacion(EstadoAutorizacion estadoAutorizacion);

    // Para Estudiante: ver solo contenidos autorizados de una asignatura
    List<contenido_model> findByAsignaturaIdAsignaturaAndEstadoAutorizacion(Integer idAsignatura, EstadoAutorizacion estadoAutorizacion);

    // Para Docente: ver todos sus contenidos creados
    List<contenido_model> findByProfesorIdProfesor(Integer idProfesor);
}