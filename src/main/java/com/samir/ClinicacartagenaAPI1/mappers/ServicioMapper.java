package com.samir.ClinicacartagenaAPI1.mappers;

import com.samir.ClinicacartagenaAPI1.dtos.servicio.CreateServicioRequest;
import com.samir.ClinicacartagenaAPI1.dtos.servicio.ServicioResponse;
import com.samir.ClinicacartagenaAPI1.enums.CategoriaServicio;
import com.samir.ClinicacartagenaAPI1.model.Servicio;
import org.springframework.stereotype.Component;

/**
 * Componente encargado de la transformación de datos (Mapeo) para la entidad Servicio.
 * <p>
 * Su función es convertir entre los objetos de transferencia de datos (DTOs),
 * que se usan en la API, y la entidad {@link Servicio}, que representa la tabla en la base de datos.
 */
@Component
public class ServicioMapper {

    /**
     * Convierte un DTO de creación (CreateServicioRequest) a una entidad Servicio.
     * <p>
     * Este método se usa cuando recibimos datos nuevos desde el cliente y necesitamos
     * prepararlos para guardarlos en la base de datos.
     *
     * @param servicioRequest El DTO con los datos del nuevo servicio.
     * @return Una instancia de la entidad {@link Servicio} lista para ser persistida.
     */
    public Servicio toEntity(CreateServicioRequest servicioRequest){
        // 1. Creamos una instancia vacía de la entidad Servicio
        Servicio servicio = new Servicio();

        // 2. Mapeamos los campos básicos directamente
        servicio.setNombreServicio(servicioRequest.getNombreServicio());
        servicio.setDescripcion(servicioRequest.getDescripcion());
        servicio.setPrecio(servicioRequest.getPrecio());

        // 3. Convertimos el String de la categoría al Enum correspondiente.
        // Nota: valueOf lanzará una excepción si el texto no coincide exactamente con un valor del Enum.
        servicio.setCategoria(servicioRequest.getCategoria());

        // Nota: No seteamos el ID porque es autogenerado por la BD.
        // Nota: No seteamos 'activo' porque la entidad suele tener un valor por defecto (true).

        return servicio;
    }

    /**
     * Convierte una entidad Servicio a un DTO de respuesta (ServicioResponse).
     * <p>
     * Este método se usa cuando leemos datos de la base de datos y queremos enviarlos
     * al cliente. Protege la estructura interna y formatea los datos.
     *
     * @param servicio La entidad {@link Servicio} recuperada de la base de datos.
     * @return Un DTO {@link ServicioResponse} con la información formateada.
     */
    public ServicioResponse toServicioResponse(Servicio servicio){
        // 1. Creamos la instancia del DTO de respuesta
        ServicioResponse servicioResponse = new ServicioResponse();

        // 2. Copiamos todos los datos, incluyendo el ID generado por la BD
        servicioResponse.setId(servicio.getId());
        servicioResponse.setNombreServicio(servicio.getNombreServicio());
        servicioResponse.setDescripcion(servicio.getDescripcion());
        servicioResponse.setPrecio(servicio.getPrecio());

        // 3. Convertimos el Enum a String para enviarlo en el JSON
        servicioResponse.setCategoria(servicio.getCategoria().toString());

        // 4. Incluimos el estado del servicio
        servicioResponse.setActivo(servicio.getActivo());

        return servicioResponse;
    }
}
