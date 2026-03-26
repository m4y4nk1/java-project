package com.mayank.spring_boot_backend.service.impl;

import com.mayank.spring_boot_backend.dto.TrainDto;
import com.mayank.spring_boot_backend.entity.Train;
import com.mayank.spring_boot_backend.exception.ResourceNotFoundException;
import com.mayank.spring_boot_backend.repository.TrainRepository;
import com.mayank.spring_boot_backend.service.TrainService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrainServiceImpl implements TrainService {

    private TrainRepository trainRepository;

    public TrainServiceImpl(TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    private TrainDto mapToDto(Train train){
        return new TrainDto(train.getId(), train.getName(), train.getTrainNumber(), train.getImageUrl());
    }

    private Train mapToEntity(TrainDto trainDto){
        return new Train(trainDto.getId(), trainDto.getName(), trainDto.getTrainNumber(), trainDto.getImageUrl());
    }

    @Override
    public TrainDto createTrain(TrainDto trainDto) {
        Train train = new Train();
        train.setName(trainDto.getName());
        train.setTrainNumber(trainDto.getTrainNumber());
        train.setImageUrl(trainDto.getImageUrl());

        Train savedTrain = trainRepository.save(train);
        return mapToDto(savedTrain);
    }

    @Override
    public TrainDto getTrainById(Long id) {
        Train train = trainRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Train not found with id: " + id)
        );
        return mapToDto(train);
    }

    @Override
    public List<TrainDto> getAllTrains() {
        List<Train> trains = trainRepository.findAll();
        return trains.stream().map(this::mapToDto).collect(Collectors.toList());
    }
}
