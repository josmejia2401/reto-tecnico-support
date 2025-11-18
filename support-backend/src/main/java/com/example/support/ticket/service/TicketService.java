package com.example.support.ticket.service;

import com.example.support.common.exception.NotFoundException;
import com.example.support.ticket.dto.TicketCreateRequest;
import com.example.support.ticket.dto.TicketResponse;
import com.example.support.ticket.dto.TicketUpdateRequest;
import com.example.support.ticket.entity.TicketEntity;
import com.example.support.ticket.entity.TicketStatus;
import com.example.support.ticket.repository.TicketRepository;
import com.example.support.user.entity.UserEntity;
import com.example.support.user.repository.UserRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public TicketResponse create(TicketCreateRequest request) {
        UserEntity user = userRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        TicketEntity entity = new TicketEntity();
        entity.setDescripcion(request.getDescripcion());
        entity.setUsuario(user);
        entity.setStatus(request.getStatus());

        TicketEntity saved = ticketRepository.save(entity);
        return toResponse(saved);
    }

    public TicketResponse update(UUID id, TicketUpdateRequest request) {
        TicketEntity entity = ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket no encontrado"));

        entity.setDescripcion(request.getDescripcion());
        entity.setStatus(request.getStatus());

        TicketEntity saved = ticketRepository.save(entity);
        return toResponse(saved);
    }

    public void delete(UUID id) {
        if (!ticketRepository.existsById(id)) {
            throw new NotFoundException("Ticket no encontrado");
        }
        ticketRepository.deleteById(id);
    }

    public TicketResponse getById(UUID id) {
        TicketEntity entity = ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket no encontrado"));
        return toResponse(entity);
    }

    public Page<TicketResponse> search(TicketStatus status, UUID usuarioId, Pageable pageable) {
        Page<TicketEntity> page;

        if (status != null && usuarioId != null) {
            page = ticketRepository.findByStatusAndUsuario_Id(status, usuarioId, pageable);
        } else if (status != null) {
            page = ticketRepository.findByStatus(status, pageable);
        } else if (usuarioId != null) {
            page = ticketRepository.findByUsuario_Id(usuarioId, pageable);
        } else {
            page = ticketRepository.findAll(pageable);
        }

        return page.map(this::toResponse);
    }

    @Cacheable(value = "ticketsPorUsuario", key = "#usuarioId")
    public Page<TicketResponse> getTicketsByUsuario(UUID usuarioId, Pageable pageable) {
        return ticketRepository.findByUsuario_Id(usuarioId, pageable)
                .map(this::toResponse);
    }

    private TicketResponse toResponse(TicketEntity entity) {
        TicketResponse resp = new TicketResponse();
        resp.setId(entity.getId());
        resp.setDescripcion(entity.getDescripcion());
        resp.setUsuarioId(entity.getUsuario().getId());
        resp.setStatus(entity.getStatus());
        resp.setFechaCreacion(entity.getFechaCreacion());
        resp.setFechaActualizacion(entity.getFechaActualizacion());
        return resp;
    }
}
