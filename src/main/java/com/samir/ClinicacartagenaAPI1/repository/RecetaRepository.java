package com.samir.ClinicacartagenaAPI1.repository;

import com.samir.ClinicacartagenaAPI1.model.Receta;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Schema(description = "Repositorio de recetas médicas")
public interface RecetaRepository extends JpaRepository<Receta, Long> {
}
