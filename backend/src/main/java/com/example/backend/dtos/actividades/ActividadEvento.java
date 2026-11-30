package com.example.backend.dtos.actividades;

import java.time.Instant;
import java.util.UUID;

public record ActividadEvento(
                UUID idevento,
                String idEspacio,
                TipoEvento tipoEvento,
                String idActividad,
                ActividadSocketDTO actividadSocketDTO,
                Instant ocurridoEn) {
}