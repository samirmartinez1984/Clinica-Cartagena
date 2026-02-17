package com.samir.ClinicacartagenaAPI1.mappers;

import com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra.CreateOrdenCompraRequest;
import com.samir.ClinicacartagenaAPI1.dtos.OrdenCompra.OrdenCompraResponse;
import com.samir.ClinicacartagenaAPI1.model.OrdenCompra;
import com.samir.ClinicacartagenaAPI1.model.Paciente;
import com.samir.ClinicacartagenaAPI1.model.Servicio;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Componente encargado de transformar los datos relacionados con las Órdenes de Compra.
 * Convierte entre los DTO de la API y la entidad OrdenCompra de la base de datos.
 */
@Component
public class OrdenCompraMapper {

    /**
     * Convierte una solicitud de compra en una entidad OrdenCompra lista para guardar.
     *
     * @param compraRequest El DTO con los datos financieros (total, estado).
     * @param servicio      La entidad del Servicio que se está comprando (ya validada).
     * @param paciente      La entidad del Paciente que realiza la compra (ya validada).
     * @return Una entidad {@link OrdenCompra} completa.
     */
    public OrdenCompra toEntity(CreateOrdenCompraRequest compraRequest, Servicio servicio, Paciente paciente){
        OrdenCompra ordenCompra = new OrdenCompra();

        // 1. Asignamos las relaciones
        ordenCompra.setPaciente(paciente);
        ordenCompra.setServicio(servicio);

        // 2. Asignamos los datos financieros
        ordenCompra.setTotal(compraRequest.getTotal());
        ordenCompra.setEstadoPago(compraRequest.getEstadoPago());

        // 3. Asignamos la fecha actual
        ordenCompra.setFechaCompra(LocalDateTime.now());

        return ordenCompra;
    }

    /**
     * Convierte una entidad OrdenCompra en un DTO de respuesta enriquecido.
     *
     * @param ordenCompra La entidad recuperada de la base de datos.
     * @return Un DTO {@link OrdenCompraResponse} con la información de la compra,
     *         incluyendo los nombres del servicio y del paciente.
     */
    public OrdenCompraResponse toOrdenCompraResponse(OrdenCompra ordenCompra){
        OrdenCompraResponse response = new OrdenCompraResponse();

        // 1. Datos básicos
        response.setId(ordenCompra.getId());
        response.setTotal(ordenCompra.getTotal());
        response.setEstadoPago(ordenCompra.getEstadoPago());
        response.setFechaCompra(ordenCompra.getFechaCompra());

        // 2. Datos enriquecidos (Nombres)
        // Verificamos que las relaciones no sean nulas para evitar NullPointerException
        if (ordenCompra.getServicio() != null) {
            response.setNombreServicio(ordenCompra.getServicio().getNombreServicio());
        }

        if (ordenCompra.getPaciente() != null) {
            response.setNombrePaciente(ordenCompra.getPaciente().getNombre());
        }

        return response;
    }
}
