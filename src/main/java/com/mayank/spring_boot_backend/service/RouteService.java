package com.mayank.spring_boot_backend.service;

import com.mayank.spring_boot_backend.dto.RouteDto;
import java.util.List;

public interface RouteService {
    RouteDto createRoute(RouteDto routeDto);
    List<RouteDto> getRoutesBetweenStations(Long sourceId, Long destinationId);
    List<RouteDto> getAllRoutes();
    RouteDto getRouteById(Long id);
}
