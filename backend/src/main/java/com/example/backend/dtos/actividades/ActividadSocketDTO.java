package com.example.backend.dtos.actividades;

import java.time.LocalDateTime;

public record ActividadSocketDTO(
        String idActividad,
        String nombreActividad,
        String descripcionActividad,
        String color,
        LocalDateTime createAt,
        LocalDateTime updateAt) {

}
