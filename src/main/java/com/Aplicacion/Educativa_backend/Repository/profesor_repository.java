package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.profesor_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface profesor_repository extends JpaRepository<profesor_model, Integer> {
    Optional<profesor_model> findByUsuarioIdUsuario(Integer idUsuario);
}