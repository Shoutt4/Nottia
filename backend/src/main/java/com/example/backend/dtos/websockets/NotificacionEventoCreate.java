package com.example.backend.dtos.websockets;

import java.util.UUID;

import com.example.backend.dtos.notificacion.NotificacionResponseDTO;

public record NotificacionEventoCreate(
        String idUsuario,
        NotificacionResponseDTO notificacionResponseDTO) {
}
