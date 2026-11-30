package com.example.backend.dtos.actividades;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record PlanificacionSemanaSocketRequest(
        UUID idevento,
        String idEspacio,
        TipoEvento tipoEvento,
        List<PlanificacionSemanaResponseDTO> planificacionSemanaResponseDTOs,
        Instant ocurridoEn) {

}
