package com.mayank.spring_boot_backend.dto;

import java.time.LocalDateTime;

public class RouteDto {
    private Long id;
    private TrainDto train;
    private StationDto sourceStation;
    private StationDto destinationStation;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status;

    public RouteDto() {}

    public RouteDto(Long id, TrainDto train, StationDto sourceStation, StationDto destinationStation, LocalDateTime departureTime, LocalDateTime arrivalTime, String status) {
        this.id = id;
        this.train = train;
        this.sourceStation = sourceStation;
        this.destinationStation = destinationStation;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public TrainDto getTrain() { return train; }
    public void setTrain(TrainDto train) { this.train = train; }

    public StationDto getSourceStation() { return sourceStation; }
    public void setSourceStation(StationDto sourceStation) { this.sourceStation = sourceStation; }

    public StationDto getDestinationStation() { return destinationStation; }
    public void setDestinationStation(StationDto destinationStation) { this.destinationStation = destinationStation; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
