package com.mayank.spring_boot_backend.service.impl;

import com.mayank.spring_boot_backend.dto.RouteDto;
import com.mayank.spring_boot_backend.dto.StationDto;
import com.mayank.spring_boot_backend.dto.TrainDto;
import com.mayank.spring_boot_backend.entity.Route;
import com.mayank.spring_boot_backend.entity.Station;
import com.mayank.spring_boot_backend.entity.Train;
import com.mayank.spring_boot_backend.exception.ResourceNotFoundException;
import com.mayank.spring_boot_backend.repository.RouteRepository;
import com.mayank.spring_boot_backend.repository.StationRepository;
import com.mayank.spring_boot_backend.repository.TrainRepository;
import com.mayank.spring_boot_backend.service.RouteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RouteServiceImpl implements RouteService {

    private RouteRepository routeRepository;
    private TrainRepository trainRepository;
    private StationRepository stationRepository;

    public RouteServiceImpl(RouteRepository routeRepository, TrainRepository trainRepository, StationRepository stationRepository) {
        this.routeRepository = routeRepository;
        this.trainRepository = trainRepository;
        this.stationRepository = stationRepository;
    }

    private RouteDto mapToDto(Route route){
        TrainDto trainDto = new TrainDto(route.getTrain().getId(), route.getTrain().getName(), route.getTrain().getTrainNumber(), route.getTrain().getImageUrl());
        StationDto sourceDto = new StationDto(route.getSourceStation().getId(), route.getSourceStation().getName(), route.getSourceStation().getLocationCode());
        StationDto destDto = new StationDto(route.getDestinationStation().getId(), route.getDestinationStation().getName(), route.getDestinationStation().getLocationCode());

        return new RouteDto(route.getId(), trainDto, sourceDto, destDto, route.getDepartureTime(), route.getArrivalTime(), route.getStatus());
    }

    @Override
    public RouteDto createRoute(RouteDto routeDto) {
        Train train = trainRepository.findById(routeDto.getTrain().getId()).orElseThrow(
                () -> new ResourceNotFoundException("Train not found with id: " + routeDto.getTrain().getId())
        );

        Station sourceStation = stationRepository.findById(routeDto.getSourceStation().getId()).orElseThrow(
                () -> new ResourceNotFoundException("Station not found with id: " + routeDto.getSourceStation().getId())
        );

        Station destinationStation = stationRepository.findById(routeDto.getDestinationStation().getId()).orElseThrow(
                () -> new ResourceNotFoundException("Station not found with id: " + routeDto.getDestinationStation().getId())
        );

        Route route = new Route();
        route.setTrain(train);
        route.setSourceStation(sourceStation);
        route.setDestinationStation(destinationStation);
        route.setDepartureTime(routeDto.getDepartureTime());
        route.setArrivalTime(routeDto.getArrivalTime());
        route.setStatus(routeDto.getStatus() != null ? routeDto.getStatus() : "ON TIME");

        Route savedRoute = routeRepository.save(route);
        return mapToDto(savedRoute);
    }

    @Override
    public List<RouteDto> getRoutesBetweenStations(Long sourceId, Long destinationId) {
        List<Route> routes = routeRepository.findBySourceStationIdAndDestinationStationId(sourceId, destinationId);
        return routes.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public List<RouteDto> getAllRoutes() {
        List<Route> routes = routeRepository.findAll();
        return routes.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public RouteDto getRouteById(Long id) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Route not found with id: " + id));
        return mapToDto(route);
    }
}
