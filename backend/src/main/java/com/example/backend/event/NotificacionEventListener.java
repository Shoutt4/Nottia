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
        notificacionWebSocketService.enviarNotificacion(eventoCreate.idUsuario(),
                eventoCreate.notificacionResponseDTO());
    }
}
