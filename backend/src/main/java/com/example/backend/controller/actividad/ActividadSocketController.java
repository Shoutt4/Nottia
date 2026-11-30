package com.example.backend.controller.actividad;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dtos.actividades.ActividadSocketDTO;
import com.example.backend.dtos.actividades.ActividadSocketRequest;
import com.example.backend.service.actividades.ActividadesSocketService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/actividades/scoket")
@RequiredArgsConstructor
public class ActividadSocketController {

    private final ActividadesSocketService actividadesSocketService;

    @PostMapping("/created")
    public ResponseEntity<ActividadSocketDTO> createActividad(@Valid @RequestBody ActividadSocketRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                this.actividadesSocketService.registerActovodad(request));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ActividadSocketDTO> toUpdateActividad(@Valid @RequestBody ActividadSocketRequest request,
            @PathVariable String id) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(this.actividadesSocketService.updateActividad(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteActividad(@Valid @PathVariable String id) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(this.actividadesSocketService.deleteActividad(id));
    }

}
