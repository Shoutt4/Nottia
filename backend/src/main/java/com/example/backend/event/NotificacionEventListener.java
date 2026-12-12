package com.example.backend.event;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.example.backend.dtos.websockets.NotificacionEventoCreate;
import com.example.backend.service.websocket.NotificacionWebSocketService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NotificacionEventListener {

    private final NotificacionWebSocketService notificacionWebSocketService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void createEvento(NotificacionEventoCreate eventoCreate) {

        System.out.println("========== EVENTO RECIBIDO ==========");
        System.out.println("Usuario: " + eventoCreate.idUsuario());
        System.out.println("Notificación: " + eventoCreate.notificacionResponseDTO());
        notificacionWebSocketService.enviarNotificacion(
                eventoCreate.notificacionResponseDTO());

        System.out.println("========== EVENTO PROCESADO ==========");
    }

}
