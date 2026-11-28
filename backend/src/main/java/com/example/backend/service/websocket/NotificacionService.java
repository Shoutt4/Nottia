package com.example.backend.service.websocket;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.example.backend.dtos.websockets.NotificacionDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificacionService {
    private final SimpMessagingTemplate simpMessagingTemplate;

    public void notificacion(NotificacionDTO notificacionDTO) {
        simpMessagingTemplate.convertAndSend(
                "/topic/notificaciones", notificacionDTO);
    }
}
