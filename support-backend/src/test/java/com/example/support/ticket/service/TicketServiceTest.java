package com.example.support.ticket.service;

import com.example.support.common.exception.NotFoundException;
import com.example.support.ticket.dto.TicketCreateRequest;
import com.example.support.ticket.entity.TicketStatus;
import com.example.support.ticket.repository.TicketRepository;
import com.example.support.user.entity.UserEntity;
import com.example.support.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

public class TicketServiceTest {

    private final TicketRepository ticketRepository = mock(TicketRepository.class);
    private final UserRepository userRepository = mock(UserRepository.class);

    private final TicketService service = new TicketService(ticketRepository, userRepository);

    @Test
    void createShouldFailWhenUserNotFound() {
        UUID userId = UUID.randomUUID();
        TicketCreateRequest req = new TicketCreateRequest();
        req.setDescripcion("Test");
        req.setUsuarioId(userId);
        req.setStatus(TicketStatus.ABIERTO);

        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.create(req))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void searchWithoutFiltersShouldCallFindAll() {
        Pageable pageable = PageRequest.of(0, 10);
        when(ticketRepository.findAll(pageable))
                .thenReturn(new PageImpl<>(Collections.emptyList()));

        service.search(null, null, pageable);

        verify(ticketRepository).findAll(pageable);
    }
}
