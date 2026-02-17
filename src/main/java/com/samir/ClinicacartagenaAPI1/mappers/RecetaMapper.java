package com.samir.ClinicacartagenaAPI1.mappers;

import com.samir.ClinicacartagenaAPI1.dtos.detalleReceta.DetalleRecetaResponse;
import com.samir.ClinicacartagenaAPI1.dtos.receta.CreateRecetaRequest;
import com.samir.ClinicacartagenaAPI1.dtos.receta.RecetaResponse;
import com.samir.ClinicacartagenaAPI1.model.DetalleReceta;
import com.samir.ClinicacartagenaAPI1.model.HistoriaClinica;
import com.samir.ClinicacartagenaAPI1.model.Inventario;
import com.samir.ClinicacartagenaAPI1.model.Receta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper para convertir entre DTO y entidades relacionadas con Receta.
 * Se encarga de las transformaciones de Receta, incluyendo sus detalles.
 */
@Component
@RequiredArgsConstructor
public class RecetaMapper {

    private final InventarioMapper inventarioMapper;

    /**
     * Convierte un DTO de creación de receta (CreateRecetaRequest) a una entidad Receta.
     * Este método ensambla la entidad Receta y sus correspondientes detalles (DetalleReceta)
     * a partir del DTO. Establece la relación con HistoriaClinica y con cada Inventario
     * basándose en los IDs proporcionados.
     *
     * <p><b>Nota:</b> Este método no realiza operaciones de base de datos como búsquedas.
     * Simplemente crea instancias de las entidades y establece sus IDs. La capa de servicio
     * es responsable de gestionar la persistencia y la carga de las entidades completas.
     *
     * @param request El DTO CreateRecetaRequest que contiene los datos para la nueva receta.
     * @return Una entidad Receta, lista para ser persistida.
     */
    public Receta toEntity(CreateRecetaRequest request) {
        Receta receta = new Receta();
        HistoriaClinica hc = new HistoriaClinica();
        hc.setId(request.getHistoriaClinicaId());
        receta.setHistoriaClinica(hc);

        receta.setDetalles(request.getDetalles().stream().map(detalleReq -> {
                    DetalleReceta detalle = new DetalleReceta();
                    Inventario inv = new Inventario();
                    inv.setId(detalleReq.getInventarioId());
                    detalle.setInventario(inv);
                    detalle.setCantidad(detalleReq.getCantidad());
                    detalle.setReceta(receta); // Establece la relación inversa

            // Nuevos campos del detalle
            detalle.setActiva(true);
            detalle.setDosis(null);
            detalle.setDuracion(null);
            detalle.setFrecuencia(null);
            detalle.setIndicaciones(null);

            return detalle;
                }).collect(Collectors.toList()));

        return receta;
    }

    /**
     * Convierte una entidad Receta a un DTO de respuesta (RecetaResponse).
     * Este método transforma la entidad Receta en un DTO que puede ser enviado
     * como respuesta en un endpoint. Incluye la conversión de cada DetalleReceta
     * a su correspondiente DTO (DetalleRecetaResponse), el cual contiene
     * la información completa del inventario asociado.
     *
     * @param receta La entidad Receta que se va a convertir.
     * @return Un DTO RecetaResponse con la información formateada de la receta y sus detalles.
     */
    public RecetaResponse toResponse(Receta receta) {
        RecetaResponse response = new RecetaResponse();
        response.setId(receta.getId());
        response.setHistoriaClinicaId(receta.getHistoriaClinica().getId());
            response.setDetalleRecetaResponses(
                    receta.getDetalles().stream().map(detalle -> {
                        DetalleRecetaResponse detalleResp = new DetalleRecetaResponse();
                        detalleResp.setId(detalle.getId());
                        detalleResp.setCantidad(detalle.getCantidad());
                            detalleResp.setInventario(
                                    inventarioMapper.toInventarioResponse(detalle.getInventario()));

                        return detalleResp;
                    }).collect(Collectors.toList()));

        return response;
    }
}
