package com.example.backend.dtos.actividades;

import java.time.LocalDateTime;

public record EspacioCompartidoResponseDTO(

        String idEspacioCompartido,
        String nombre,
        LocalDateTime createAt,
        LocalDateTime updateAt) {

}
