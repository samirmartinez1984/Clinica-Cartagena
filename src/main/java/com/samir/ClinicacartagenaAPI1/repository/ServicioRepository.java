package com.samir.ClinicacartagenaAPI1.repository;

import com.samir.ClinicacartagenaAPI1.model.Servicio;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Schema(description = "Repositorio de servicios médicos")
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
    Boolean existsByNombreServicio(String nombreServicio);
}
