package com.example.backend.service.actividades;

import org.springframework.stereotype.Service;

import com.example.backend.dtos.actividades.EspacioCompartidoRequestDTO;
import com.example.backend.dtos.actividades.EspacioCompartidoResponseDTO;
import com.example.backend.entity.EspacioCompartido;
import com.example.backend.exception.ErrorGlobal;
import com.example.backend.mapper.actividad.EspacioCompartidoMapper;
import com.example.backend.repository.actividades.EspacioCompartidoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EspacioCompartidoService {

    private final EspacioCompartidoRepository espacioCompartidoRepository;
    private final EspacioCompartidoMapper espacioCompartidoMapper;

    public EspacioCompartidoResponseDTO createEspacio(EspacioCompartidoRequestDTO requestDTO) {

        return this.espacioCompartidoMapper.toResponse(
                this.espacioCompartidoRepository.save(
                        this.espacioCompartidoMapper.toSave(requestDTO)));
    }

    public EspacioCompartidoResponseDTO findByid(String idEspacioComparido) {
        return this.espacioCompartidoMapper.toResponse(
                this.espacioCompartidoRepository.findById(idEspacioComparido).orElseThrow(
                        () -> new ErrorGlobal("no existe el espacio que se busca", 404, false)));
    }

    public EspacioCompartidoResponseDTO updateEspacio(String idEspacioCompartido, EspacioCompartidoRequestDTO requet) {

        EspacioCompartido espacioCompartido = this.espacioCompartidoRepository.findById(idEspacioCompartido)
                .orElseThrow(() -> new ErrorGlobal("no se encontro ningu dato", 404, false));
        return this.espacioCompartidoMapper.toResponse(
                this.espacioCompartidoRepository.save(
                        this.espacioCompartidoMapper.toUpdate(requet, espacioCompartido)));
    }

    public void deleteEspacio(String idEspacioCompartido) {
        if (this.espacioCompartidoRepository.findById(idEspacioCompartido).isPresent()) {
            this.espacioCompartidoRepository.deleteById(idEspacioCompartido);
        } else {
            throw new ErrorGlobal("no se encontro ningu dato", 404, false);
        }

    }

}
