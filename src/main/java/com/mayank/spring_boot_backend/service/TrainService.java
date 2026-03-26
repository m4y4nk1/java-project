package com.mayank.spring_boot_backend.service;

import com.mayank.spring_boot_backend.dto.TrainDto;
import java.util.List;

public interface TrainService {
    TrainDto createTrain(TrainDto trainDto);
    TrainDto getTrainById(Long id);
    List<TrainDto> getAllTrains();
}
