package com.Aplicacion.Educativa_backend.Repository;

import com.Aplicacion.Educativa_backend.Model.UTP_model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UTP_repository extends JpaRepository<UTP_model, Integer> {
    Optional<UTP_model> findByUsuarioIdUsuario(Integer idUsuario);
}