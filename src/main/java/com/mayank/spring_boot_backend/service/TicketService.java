package com.mayank.spring_boot_backend.service;

import com.mayank.spring_boot_backend.dto.TicketDto;
import java.util.List;

public interface TicketService {
    TicketDto bookTicket(Long userId, Long routeId, String seatNumber);
    List<TicketDto> getUserTickets(Long userId);
    TicketDto getTicketById(Long ticketId);
}
