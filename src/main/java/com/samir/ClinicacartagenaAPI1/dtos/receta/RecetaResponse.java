package com.samir.ClinicacartagenaAPI1.dtos.receta;

import com.samir.ClinicacartagenaAPI1.dtos.detalleReceta.DetalleRecetaResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "DTO de respuesta para una receta medica.")
public class RecetaResponse {

    private Long id;
    private Long historiaClinicaId;
    private List<DetalleRecetaResponse> detalleRecetaResponses;

}


