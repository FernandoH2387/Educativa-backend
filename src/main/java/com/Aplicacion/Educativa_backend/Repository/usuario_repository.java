package com.Aplicacion.Educativa_backend.Repository;

// Ejemplo en UsuarioRepository.java:
import com.Aplicacion.Educativa_backend.Model.usuario_model;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface usuario_repository extends JpaRepository<usuario_model, Integer> {
    Optional<usuario_model> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}