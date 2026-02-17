package com.samir.ClinicacartagenaAPI1.repository;

import com.samir.ClinicacartagenaAPI1.model.Medico;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Schema(description = "Repositorio de médicos")
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    /**
     * Metodo para validar que el email del médico existe.
     * Metodo para validar que el telefono del médico existe.
     */
    boolean existsByEmail(String email);
    boolean existsByTelefono(String telefono);
}
