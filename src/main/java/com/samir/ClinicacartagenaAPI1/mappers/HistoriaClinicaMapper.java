package com.samir.ClinicacartagenaAPI1.mappers;

import org.springframework.stereotype.Component;
import com.samir.ClinicacartagenaAPI1.dtos.historiaClinica.CreateHistoriaClinicaRequest;
import com.samir.ClinicacartagenaAPI1.dtos.historiaClinica.HistoriaClinicaResponse;
import com.samir.ClinicacartagenaAPI1.model.Cita;
import com.samir.ClinicacartagenaAPI1.model.HistoriaClinica;

@Component
public class HistoriaClinicaMapper {

    /**
     * Convierte un DTO de request a una entidad HistoriaClinica. Nota: este metodo no guarda
     * en la BD. Solo crea el objeto.
     */

    public HistoriaClinica toEntity(CreateHistoriaClinicaRequest historiaClinicaRequest, Cita cita){

        HistoriaClinica historiaClinica = new HistoriaClinica();
        historiaClinica.setDiagnostico(historiaClinicaRequest.getDiagnostico());
        historiaClinica.setTratamiento(historiaClinicaRequest.getTratamiento());
        historiaClinica.setNotasMedicas(historiaClinicaRequest.getNotasMedicas());
        historiaClinica.setCita(cita);

        return historiaClinica;
    }
    /**
     * Convierte una entidad HistoriaClinica a un DTO de respuesta.
     */

    public HistoriaClinicaResponse toHistoriaClinicaResponse(HistoriaClinica historiaClinica) {

        HistoriaClinicaResponse historiaClinicaDTO = new HistoriaClinicaResponse();
        historiaClinicaDTO.setId(historiaClinica.getId());
        historiaClinicaDTO.setDiagnostico(historiaClinica.getDiagnostico());
        historiaClinicaDTO.setTratamiento(historiaClinica.getTratamiento());
        historiaClinicaDTO.setNotasMedicas(historiaClinica.getNotasMedicas());
        historiaClinicaDTO.setFechaRegistro(historiaClinica.getFechaRegistro());
        if (historiaClinica.getCita() != null) {
            historiaClinicaDTO.setCitaId(historiaClinica.getCita().getId());
        }
        return historiaClinicaDTO;
    }
}
