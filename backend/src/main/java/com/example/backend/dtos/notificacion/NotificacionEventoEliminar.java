package com.example.backend.dtos.notificacion;

import java.util.UUID;

public record NotificacionEventoEliminar(
    String idUsuario ,
    UUID idNotificacion
) {
        
}
