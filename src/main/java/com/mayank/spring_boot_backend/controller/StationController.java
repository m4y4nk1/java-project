package com.mayank.spring_boot_backend.controller;

import com.mayank.spring_boot_backend.dto.StationDto;
import com.mayank.spring_boot_backend.service.StationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stations")
public class StationController {

    private StationService stationService;

    public StationController(StationService stationService) {
        this.stationService = stationService;
    }

    @PostMapping
    public ResponseEntity<StationDto> createStation(@RequestBody StationDto stationDto){
        return new ResponseEntity<>(stationService.createStation(stationDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StationDto> getStationById(@PathVariable Long id){
        return ResponseEntity.ok(stationService.getStationById(id));
    }

    @GetMapping
    public ResponseEntity<List<StationDto>> getAllStations(){
        return ResponseEntity.ok(stationService.getAllStations());
    }
}
