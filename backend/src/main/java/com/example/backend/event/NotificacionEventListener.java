package com.example.backend.event;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.example.backend.dtos.notificacion.MarcarLeidoAllDTO;
import com.example.backend.dtos.notificacion.NotificacionEventoEliminar;
import com.example.backend.dtos.websockets.NotificacionEventoCreate;
import com.example.backend.service.notificacion.NotificacionService;
import com.example.backend.service.websocket.NotificacionWebSocketService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NotificacionEventListener {

    private final NotificacionWebSocketService notificacionWebSocketService;

    private  final NotificacionService notificacionService ;
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void createEvento(NotificacionEventoCreate eventoCreate) {
        notificacionWebSocketService.enviarNotificacion(
                eventoCreate.notificacionResponseDTO());

        notificacionWebSocketService.enviarContador(eventoCreate.idUsuario(),(int) this.notificacionService.countByNoLeidos().get("no leidos"));
       
    }

    @TransactionalEventListener(phase =TransactionPhase.AFTER_COMMIT)
    public  void notifiacaionUpdate(NotificacionEventoCreate eventoCreate){
        this.notificacionWebSocketService.enviarNotificacion(
            eventoCreate.notificacionResponseDTO()
        );

        this.notificacionWebSocketService.enviarContador(eventoCreate.idUsuario(), (int) this.notificacionService.countByNoLeidos().get("no leidos"));
    }
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void marcarTodoLeidos(MarcarLeidoAllDTO marcarLeidoAllDTO){
        this.notificacionWebSocketService.marcarTodosComoLeido(marcarLeidoAllDTO.idUsuario());   
        this.notificacionWebSocketService.enviarContador(marcarLeidoAllDTO.idUsuario(),
        (int) this.notificacionService.countByNoLeidos().get("no leidos")
      );
    }
    @TransactionalEventListener(phase =TransactionPhase.AFTER_COMMIT)
    public  void  eliminarNotificacion(NotificacionEventoEliminar notificacionEventoEliminar){
    
        this.notificacionWebSocketService.eliminarNotificacionSocket(
            notificacionEventoEliminar.idUsuario() ,notificacionEventoEliminar.idNotificacion()
        );
        this.notificacionWebSocketService.enviarContador(notificacionEventoEliminar.idUsuario(),
        (int)this.notificacionService.countByNoLeidos().get("no leidos"));
    }
}
