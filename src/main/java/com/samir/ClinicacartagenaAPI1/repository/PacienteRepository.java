package com.samir.ClinicacartagenaAPI1.repository;

import com.samir.ClinicacartagenaAPI1.model.Paciente;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Schema(description = "Repositorio de pacientes")
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    /**
     * Metodo para validar que el documento del paciente existe.
     * Metodo para validar que el telefono del paciente existe.
     */
    boolean existsByDocumento(String documento);
    boolean existsByTelefono(String telefono);
    Optional<Paciente> findByDocumentoAndIdNot(String documento, Long id);

    Optional<Paciente> findByTelefonoAndIdNot(String telefono, Long pacienteId);
}
