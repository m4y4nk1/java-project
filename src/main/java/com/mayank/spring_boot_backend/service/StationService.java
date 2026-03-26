package com.mayank.spring_boot_backend.service;

import com.mayank.spring_boot_backend.dto.StationDto;
import java.util.List;

public interface StationService {
    StationDto createStation(StationDto stationDto);
    StationDto getStationById(Long id);
    List<StationDto> getAllStations();
}
