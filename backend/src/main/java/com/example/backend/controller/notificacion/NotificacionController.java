package com.example.backend.controller.notificacion;

import com.example.backend.service.auth.CurrentUserService;

import java.util.Map;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dtos.notificacion.NotificacionRequestDTO;
import com.example.backend.dtos.notificacion.NotificacionResponseDTO;
import com.example.backend.service.notificacion.NotificacionService;
import com.example.backend.service.websocket.NotificacionWebSocketService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notificacion")
public class NotificacionController {

    private final CurrentUserService currentUserService;
    private final NotificacionService notificacionService;
    private final NotificacionWebSocketService notificacionWebSocketService;

    @PreAuthorize("hasRole('USUARIO')")
    @PostMapping("/save")
    public ResponseEntity<NotificacionResponseDTO> createNotificacion(
            @Valid @RequestBody NotificacionRequestDTO requestDTO) {

        return ResponseEntity.status(HttpStatus.CREATED).body(this.notificacionService.createNotificacion(requestDTO));

    }

    @PreAuthorize("hasRole('USUARIO')")
    @GetMapping("/all")

    public ResponseEntity<Page<NotificacionResponseDTO>> getAll(@Valid Pageable pageable) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(
                this.notificacionService.getAll(pageable));
    }

    @PreAuthorize("hasRole('USUARIO')")
    @PatchMapping("/update/leido/{id}")
    public ResponseEntity<Map<String, Object>> marcarLeido(@Valid @PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(this.notificacionService.marcarLeido(id));
    }

    @PreAuthorize("hasRole('USUARIO')")
    @GetMapping("/count/no-leidos")
    public  ResponseEntity<Map<String,Object>> countNoLeidos(){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(this
            .notificacionService.countByNoLeidos()
        );
    }

    @PreAuthorize("hasRole('USUARIO')")
    @PatchMapping("/update/all/no-leidos")
    public ResponseEntity<Map<String,Object>> updateAllNoLeidos(){
        return  ResponseEntity.status(HttpStatus.ACCEPTED).body(this.notificacionService.marcarTodosLeido());
    }

    @PreAuthorize("hasRole('USUARIO')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String,Object>> deleteNotificacion(@Valid @PathVariable UUID id){
        return  ResponseEntity.status(HttpStatus.ACCEPTED).body(this.notificacionService.eliminarNotificacion(id));
    }
}
