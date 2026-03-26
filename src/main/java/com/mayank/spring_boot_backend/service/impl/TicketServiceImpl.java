package com.mayank.spring_boot_backend.service.impl;

import com.mayank.spring_boot_backend.dto.RouteDto;
import com.mayank.spring_boot_backend.dto.StationDto;
import com.mayank.spring_boot_backend.dto.TicketDto;
import com.mayank.spring_boot_backend.dto.TrainDto;
import com.mayank.spring_boot_backend.entity.Route;
import com.mayank.spring_boot_backend.entity.Ticket;
import com.mayank.spring_boot_backend.entity.User;
import com.mayank.spring_boot_backend.exception.ResourceNotFoundException;
import com.mayank.spring_boot_backend.repository.RouteRepository;
import com.mayank.spring_boot_backend.repository.TicketRepository;
import com.mayank.spring_boot_backend.repository.UserRepository;
import com.mayank.spring_boot_backend.service.TicketService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final RouteRepository routeRepository;

    public TicketServiceImpl(TicketRepository ticketRepository, UserRepository userRepository, RouteRepository routeRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.routeRepository = routeRepository;
    }

    @Override
    public TicketDto bookTicket(Long userId, Long routeId, String seatNumber) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        Route route = routeRepository.findById(routeId)
                .orElseThrow(() -> new ResourceNotFoundException("Route not found with id: " + routeId));

        Ticket ticket = new Ticket();
        ticket.setUser(user);
        ticket.setRoute(route);
        ticket.setSeatNumber(seatNumber);
        
        // Let's hardcode a base price for now; could be based on distance in the future
        ticket.setPrice(45.50);
        ticket.setBookingTime(LocalDateTime.now());

        Ticket savedTicket = ticketRepository.save(ticket);
        return mapToDto(savedTicket);
    }

    @Override
    public List<TicketDto> getUserTickets(Long userId) {
        List<Ticket> tickets = ticketRepository.findByUserIdOrderByBookingTimeDesc(userId);
        return tickets.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public TicketDto getTicketById(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + ticketId));
        return mapToDto(ticket);
    }

    private TicketDto mapToDto(Ticket ticket) {
        Route route = ticket.getRoute();
        TrainDto trainDto = new TrainDto(route.getTrain().getId(), route.getTrain().getName(), route.getTrain().getTrainNumber(), route.getTrain().getImageUrl());
        StationDto sourceDto = new StationDto(route.getSourceStation().getId(), route.getSourceStation().getName(), route.getSourceStation().getLocationCode());
        StationDto destDto = new StationDto(route.getDestinationStation().getId(), route.getDestinationStation().getName(), route.getDestinationStation().getLocationCode());
        
        RouteDto routeDto = new RouteDto(route.getId(), trainDto, sourceDto, destDto, route.getDepartureTime(), route.getArrivalTime(), route.getStatus());
        
        return new TicketDto(
            ticket.getId(),
            ticket.getUser().getId(),
            routeDto,
            ticket.getSeatNumber(),
            ticket.getPrice(),
            ticket.getBookingTime()
        );
    }
}
