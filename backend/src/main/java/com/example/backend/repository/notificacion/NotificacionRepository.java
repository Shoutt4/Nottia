package com.example.backend.repository.notificacion;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.backend.entity.Notificacion;

@Repository
public interface NotificacionRepository extends JpaRepository<Notificacion, UUID> {

    Page<Notificacion> findByUsuario_idUsuario(String idUsuario, Pageable pageable);

    int countByUsuario_idUsuario(String idUsuario);

    Page<Notificacion> findByLeidaAndUsuario_idUsuarioIs(boolean leido, String idUsuario, Pageable page);

    int countByLeidaAndUsuario_idUsuario(boolean leido, String idUsuario);

    Optional<Notificacion> findByIdAndUsuario_idUsuario(UUID id, String idUsuario);

    int countByLeidaFalseAndUsuario_idUsuario(String idUsuario);

    @Modifying
    @Query("UPDATE Notificacion n SET n.leida=true WHERE n.leida=false AND n.usuario.idUsuario=:idUsuario")
    int marcarLedioAll(
        @Param("idUsuario") String idUsuario
    );
}
