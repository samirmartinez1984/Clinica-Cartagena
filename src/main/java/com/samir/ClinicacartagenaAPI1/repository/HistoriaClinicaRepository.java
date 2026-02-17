package com.samir.ClinicacartagenaAPI1.repository;

import com.samir.ClinicacartagenaAPI1.model.HistoriaClinica;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Schema(description = "Repositorio de historias clínicas")
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Long> {

    boolean existsByCitaId(Long citaId);
}
