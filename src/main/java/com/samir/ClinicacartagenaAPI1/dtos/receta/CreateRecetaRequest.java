package com.samir.ClinicacartagenaAPI1.dtos.receta;

import com.samir.ClinicacartagenaAPI1.dtos.detalleReceta.CreateDetalleRecetaRequest;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "DTO para crear una receta médica con varios medicamentos")
public class CreateRecetaRequest {

    @NotNull(message = "La historia clínica no puede ser nula")
    private Long historiaClinicaId;

    @NotEmpty(message = "Debe incluir al menos un medicamento")
    private List<CreateDetalleRecetaRequest> detalles; // lista de medicamentos recetados
}