package com.samir.ClinicacartagenaAPI1.repository;

import com.samir.ClinicacartagenaAPI1.model.Usuario;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Schema(description = "Repositorio de usuarios")
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    Boolean existsByEmail(String email);
    Optional<Usuario> findByEmailAndIdNot(String email, Long id);
}
