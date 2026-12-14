package com.example.backend.security;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;

import com.example.backend.exception.ErrorGlobal;
import com.example.backend.service.notificacion.NotificacionService;
import com.example.backend.service.websocket.NotificacionWebSocketService;

import jakarta.validation.constraints.Null;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@Component
public class WebsocketConnectionListener {
    
    private  final NotificacionService notificacionService ;
    private  final NotificacionWebSocketService notificacionWebSocketService ;

    @EventListener
    public  void handleSessionConected(SessionConnectEvent event){
        StompHeaderAccessor stompHeaderAccessor = StompHeaderAccessor.wrap(event.getMessage());
        if (stompHeaderAccessor.getUser()==null) {
            throw new ErrorGlobal("usuario no autebnticado", 404, false);
        }
        String idUsaurio = stompHeaderAccessor.getUser().getName();

        int cantidadNoLeidos = (int)this.notificacionService.countByNoLeidos().get("no leidos");

        this.notificacionWebSocketService.enviarContador(idUsaurio, cantidadNoLeidos);

        System.out.println("contador inicial + evento" + cantidadNoLeidos);
    }
}
