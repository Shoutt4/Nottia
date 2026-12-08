package com.example.backend.dtos.notificacion;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.example.backend.entity.Usuario;
import com.example.backend.dtos.notificacion.TipoNotificacion;

public record NotificacionResponseDTO(

        UUID id,
        String usuario,
        String titulo,
        TipoNotificacion tipo,
        boolean leida,
        LocalDateTime createAt,
        LocalDateTime updateAt) {

}
