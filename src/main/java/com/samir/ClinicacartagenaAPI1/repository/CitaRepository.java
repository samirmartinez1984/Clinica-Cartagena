package com.samir.ClinicacartagenaAPI1.repository;

import com.samir.ClinicacartagenaAPI1.model.Cita;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
@Schema(description = "Repositorio de citas médicas")
public interface CitaRepository extends JpaRepository<Cita, Long> {
    /**
     * Metodo para confirmar que el médico no tenga una cita para una fecha y hora determinada
     */
    boolean existsByMedicoIdAndFechaHora(Long medicoId, LocalDateTime fechaHora);
}
