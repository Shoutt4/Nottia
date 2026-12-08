package com.example.backend.service.websocket;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.example.backend.dtos.notificacion.NotificacionResponseDTO;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class NotificacionWebSocketService {
    private final SimpMessagingTemplate simpleMailMessage;

    public void enviarNotificacion(String idUsuario, NotificacionResponseDTO responseDTO) {

        simpleMailMessage.convertAndSendToUser(
                idUsuario,
                "/queue/notificaciones",
                responseDTO);
    }
}
