package com.samir.ClinicacartagenaAPI1.mappers;

import com.samir.ClinicacartagenaAPI1.dtos.inventario.CreateInventarioRequest;
import com.samir.ClinicacartagenaAPI1.dtos.inventario.InventarioResponse;
import com.samir.ClinicacartagenaAPI1.model.Inventario;
import org.springframework.stereotype.Component;

@Component
public class InventarioMapper {

    /**
     * Convierte un DTO de request a una entidad inventario. Nota: este metodo no guarda
     * en la BD. Solo crea el objeto. Las entidades
     */
    public Inventario toEntity(CreateInventarioRequest inventarioRequest) {

        Inventario inventario = new Inventario();
        inventario.setNombreMedicamento(inventarioRequest.getNombreMedicamento());
        inventario.setCantidadDisponible(inventarioRequest.getCantidadDisponible());
        inventario.setPresentacion(inventarioRequest.getPresentacion());
        inventario.setCantidadMinima(inventarioRequest.getCantidadMinima());
        inventario.setFechaIngreso(inventarioRequest.getFechaIngreso());
        inventario.setFechaVencimiento(inventarioRequest.getFechaVencimiento());
        inventario.setObservaciones(inventarioRequest.getObservaciones());
        return inventario;
    }
    /**
     * Convierte una entidad inventario a un DTO de respuesta.
     */
    public InventarioResponse toInventarioResponse(Inventario inventario) {

        InventarioResponse inventarioResponse = new InventarioResponse();
        inventarioResponse.setId(inventario.getId());
        inventarioResponse.setNombreMedicamento(inventario.getNombreMedicamento());
        inventarioResponse.setPresentacion(inventario.getPresentacion());
        inventarioResponse.setCantidadDisponible(inventario.getCantidadDisponible());
        inventarioResponse.setCantidadMinima(inventario.getCantidadMinima());
        if (inventario.getFechaIngreso() != null) {
            inventarioResponse.setFechaIngreso(inventario.getFechaIngreso());
        }
        if (inventario.getFechaVencimiento() != null) {
            inventarioResponse.setFechaVencimiento(inventario.getFechaVencimiento());
        }
        inventarioResponse.setObservaciones(inventario.getObservaciones());
        return inventarioResponse;
    }
}


