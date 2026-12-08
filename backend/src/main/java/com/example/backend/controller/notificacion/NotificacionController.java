package com.example.backend.controller.notificacion;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dtos.notificacion.NotificacionRequestDTO;
import com.example.backend.dtos.notificacion.NotificacionResponseDTO;
import com.example.backend.service.notificacion.NotificacionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notificacion")
public class NotificacionController {

    private final NotificacionService notificacionService;

    @PreAuthorize("hasRole('USUARIO')")
    @PostMapping("/save")
    public ResponseEntity<NotificacionResponseDTO> createNotificacion(
            @Valid @RequestBody NotificacionRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.notificacionService.createNotificacion(requestDTO));
    }
}
