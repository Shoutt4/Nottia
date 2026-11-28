package com.example.backend.controller.websockets;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.example.backend.dtos.websockets.NotificacionDTO;
import com.example.backend.service.websocket.NotificacionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class WebSocketController {
    private final NotificacionService notificacionService;

    @MessageMapping("/notificaciones")
    public void notificacion(
            @Payload NotificacionDTO notificacionDTO) {
        this.notificacionService.notificacion(notificacionDTO);
    }
}
