package com.mayank.spring_boot_backend.controller;

import com.mayank.spring_boot_backend.dto.RouteDto;
import com.mayank.spring_boot_backend.service.RouteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @PostMapping
    public ResponseEntity<RouteDto> createRoute(@RequestBody RouteDto routeDto){
        return new ResponseEntity<>(routeService.createRoute(routeDto), HttpStatus.CREATED);
    }

    @GetMapping("/search")
    public ResponseEntity<List<RouteDto>> getRoutesBetweenStations(@RequestParam Long sourceId, @RequestParam Long destinationId){
        return ResponseEntity.ok(routeService.getRoutesBetweenStations(sourceId, destinationId));
    }

    @GetMapping
    public ResponseEntity<List<RouteDto>> getAllRoutes(){
        return ResponseEntity.ok(routeService.getAllRoutes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RouteDto> getRouteById(@PathVariable Long id){
        return ResponseEntity.ok(routeService.getRouteById(id));
    }
}
