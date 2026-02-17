package com.samir.ClinicacartagenaAPI1.mappers;

import com.samir.ClinicacartagenaAPI1.dtos.medico.CreateMedicoRequest;
import com.samir.ClinicacartagenaAPI1.dtos.medico.MedicoResponse;
import com.samir.ClinicacartagenaAPI1.model.Medico;
import org.springframework.stereotype.Component;

@Component
public class MedicoMapper {

    /**
     * Convierte un DTO de request a una entidad médico. Nota: este metodo no guarda
     * en la BD. Solo crea el objeto.
     */
    public Medico toEntity(CreateMedicoRequest medicoRequest) {

        Medico medico = new Medico();
        medico.setNombre(medicoRequest.getNombre());
        medico.setEspecialidad(medicoRequest.getEspecialidad());
        medico.setTelefono(medicoRequest.getTelefono());
        medico.setEmail(medicoRequest.getEmail());
        medico.setDocumento(medicoRequest.getDocumento());
        medico.setTipoDocumento(medicoRequest.getTipoDocumento());
        medico.setActivo(true);
        return medico;
    }

    /**
     * Convierte una entidad Médico a un DTO de respuesta.
     */

    public MedicoResponse toMedicoResponse(Medico medico) {

        MedicoResponse medicoResponse = new MedicoResponse();
        medicoResponse.setId(medico.getId());
        medicoResponse.setNombre(medico.getNombre());
        medicoResponse.setEspecialidad(medico.getEspecialidad());
        medicoResponse.setTelefono(medico.getTelefono());
        medicoResponse.setEmail(medico.getEmail());
        medicoResponse.setDireccion(medico.getDireccion());
        medicoResponse.setActivo(medico.getActivo());
        medicoResponse.setTipoDocumento(medico.getTipoDocumento());
        return medicoResponse;
    }
}


