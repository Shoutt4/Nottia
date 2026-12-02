package com.example.backend.controller.actividad;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dtos.actividades.EspacioCompartidoRequestDTO;
import com.example.backend.dtos.actividades.EspacioCompartidoResponseDTO;
import com.example.backend.service.actividades.EspacioCompartidoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/espacio/socket")
public class EspacioCompartidoController {

    private final EspacioCompartidoService espacioCompartidoService;

    @PostMapping("/save")
    public ResponseEntity<EspacioCompartidoResponseDTO> saveEspacioCompartido(
            @Valid @RequestBody EspacioCompartidoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                this.espacioCompartidoService.createEspacio(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EspacioCompartidoResponseDTO> findByIdEspacioCompartido(@Valid @PathVariable String id) {

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(
                this.espacioCompartidoService.findByid(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EspacioCompartidoResponseDTO> updateEspacioCompartido(
            @Valid @RequestBody EspacioCompartidoRequestDTO request, @PathVariable String id) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(
                this.espacioCompartidoService.updateEspacio(id, request));
    }

    @DeleteMapping("/delete/{id}")

    public ResponseEntity<Void> deleteEspacio(@Valid @PathVariable String id) {

        this.espacioCompartidoService.deleteEspacio(id);
        return ResponseEntity.ok().build();
    }
}
