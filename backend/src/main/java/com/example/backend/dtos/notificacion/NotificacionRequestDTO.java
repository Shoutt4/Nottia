package com.example.backend.dtos.notificacion;


public record NotificacionRequestDTO(

        String usuario,
        String titulo,
        TipoNotificacion tipo,
        boolean leida) {
}