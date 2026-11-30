package com.example.backend.repository.actividades;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.backend.entity.Actividades;

@Repository
public interface ActividadSocketRepository extends JpaRepository<Actividades, String> {
    boolean existsByIdActividad(String idActividad);

    Optional<Actividades> findByIdActividad(String idActividad);
}
