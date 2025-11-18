package com.example.support.ticket.repository;

import com.example.support.ticket.entity.TicketEntity;
import com.example.support.ticket.entity.TicketStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TicketRepository extends JpaRepository<TicketEntity, UUID> {

    Page<TicketEntity> findByStatus(TicketStatus status, Pageable pageable);

    Page<TicketEntity> findByUsuario_Id(UUID usuarioId, Pageable pageable);

    Page<TicketEntity> findByStatusAndUsuario_Id(TicketStatus status, UUID usuarioId, Pageable pageable);
}
