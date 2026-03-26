package com.mayank.spring_boot_backend.controller;

import com.mayank.spring_boot_backend.dto.TrainDto;
import com.mayank.spring_boot_backend.service.TrainService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trains")
public class TrainController {

    private TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @PostMapping
    public ResponseEntity<TrainDto> createTrain(@RequestBody TrainDto trainDto){
        return new ResponseEntity<>(trainService.createTrain(trainDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainDto> getTrainById(@PathVariable Long id){
        return ResponseEntity.ok(trainService.getTrainById(id));
    }

    @GetMapping
    public ResponseEntity<List<TrainDto>> getAllTrains(){
        return ResponseEntity.ok(trainService.getAllTrains());
    }
}
