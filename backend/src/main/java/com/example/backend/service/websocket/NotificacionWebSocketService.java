package com.example.backend.service.websocket;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.backend.dtos.notificacion.NotificacionResponseDTO;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class NotificacionWebSocketService {

    private final SimpMessagingTemplate simpMessagingTemplate;

    public void enviarNotificacion(NotificacionResponseDTO responseDTO) {

        simpMessagingTemplate.convertAndSendToUser(
                responseDTO.usuario(),
                "/queue/notificaciones",
                responseDTO);
    }

    public void enviarNotificacionTest(String usuario) {

        System.out.println("========= evento de prueba enviado ============");
        System.out.println("Usuario destiono " + usuario);
        simpMessagingTemplate.convertAndSendToUser(
                usuario,
                "/queue/notificaciones",
                "hola este es un test de notificacion");

        System.out.println("message enviado ");
    }

}
