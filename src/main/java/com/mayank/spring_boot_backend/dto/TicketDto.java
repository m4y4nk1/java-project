package com.mayank.spring_boot_backend.dto;

import java.time.LocalDateTime;

public class TicketDto {
    private Long id;
    private Long userId;
    private RouteDto route;
    private String seatNumber;
    private Double price;
    private LocalDateTime bookingTime;

    public TicketDto() {}

    public TicketDto(Long id, Long userId, RouteDto route, String seatNumber, Double price, LocalDateTime bookingTime) {
        this.id = id;
        this.userId = userId;
        this.route = route;
        this.seatNumber = seatNumber;
        this.price = price;
        this.bookingTime = bookingTime;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public RouteDto getRoute() { return route; }
    public void setRoute(RouteDto route) { this.route = route; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
}
