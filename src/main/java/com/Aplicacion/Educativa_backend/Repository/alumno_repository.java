package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.alumno_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface alumno_repository extends JpaRepository<alumno_model, Integer> {
    Optional<alumno_model> findByUsuarioIdUsuario(Integer idUsuario);
}