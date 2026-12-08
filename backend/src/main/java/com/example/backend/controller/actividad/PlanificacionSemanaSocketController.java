package com.example.backend.controller.actividad;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dtos.actividades.PlanificacionSemanaRequestDTO;
import com.example.backend.dtos.actividades.PlanificacionSemanaResponseDTO;
import com.example.backend.service.actividades.PlanificacionSemanServiceSocketService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/planificacion/socket")
@RequiredArgsConstructor
public class PlanificacionSemanaSocketController {
    private final PlanificacionSemanServiceSocketService planificacionSemanServiceSocketService;

    @PreAuthorize("hasRole('USUARIO')")
    @PostMapping("/save/{id}")
    public ResponseEntity<List<PlanificacionSemanaResponseDTO>> toSavePlanificacion(
            @Valid @RequestBody List<PlanificacionSemanaRequestDTO> requestDTOs,
            @PathVariable String id) {
        return ResponseEntity.status(
                HttpStatus.CREATED).body(this.planificacionSemanServiceSocketService.saveAll(requestDTOs, id));
    }

    @PreAuthorize("hasRole('USUARIO')")
    @PutMapping("/update/{id}/{espacio}")
    public ResponseEntity<PlanificacionSemanaResponseDTO> updatePlanificacionSemana(
            @Valid @RequestBody PlanificacionSemanaRequestDTO requestDTO, @PathVariable String id,
            @PathVariable String espacio) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(this.planificacionSemanServiceSocketService.updatePlanificacion(id, requestDTO, espacio));
    }

    @PreAuthorize("hasRole('USUARIO')")
    @DeleteMapping("/delete/{id}/{idEspacio}")
    public ResponseEntity<Map<String, Object>> deletePlanificacionSemana(@Valid @PathVariable String id,
            @PathVariable String idEspacio) {

        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(this.planificacionSemanServiceSocketService.deletePlanificacion(id, idEspacio));
    }
}
