package com.mayank.spring_boot_backend.controller;

import com.mayank.spring_boot_backend.dto.TicketDto;
import com.mayank.spring_boot_backend.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/book")
    public ResponseEntity<TicketDto> bookTicket(@RequestBody Map<String, Object> payload) {
        Long userId = Long.valueOf(payload.get("userId").toString());
        Long routeId = Long.valueOf(payload.get("routeId").toString());
        String seatNumber = payload.getOrDefault("seatNumber", "A1").toString();
        
        TicketDto ticketDto = ticketService.bookTicket(userId, routeId, seatNumber);
        return new ResponseEntity<>(ticketDto, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TicketDto>> getUserTickets(@PathVariable Long userId) {
        List<TicketDto> tickets = ticketService.getUserTickets(userId);
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketDto> getTicketById(@PathVariable("id") Long ticketId) {
        TicketDto ticketDto = ticketService.getTicketById(ticketId);
        return ResponseEntity.ok(ticketDto);
    }
}
