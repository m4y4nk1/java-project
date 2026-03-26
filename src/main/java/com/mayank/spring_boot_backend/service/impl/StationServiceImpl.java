package com.mayank.spring_boot_backend.service.impl;

import com.mayank.spring_boot_backend.dto.StationDto;
import com.mayank.spring_boot_backend.entity.Station;
import com.mayank.spring_boot_backend.exception.ResourceNotFoundException;
import com.mayank.spring_boot_backend.repository.StationRepository;
import com.mayank.spring_boot_backend.service.StationService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StationServiceImpl implements StationService {

    private StationRepository stationRepository;

    public StationServiceImpl(StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    private StationDto mapToDto(Station station){
        return new StationDto(station.getId(), station.getName(), station.getLocationCode());
    }

    private Station mapToEntity(StationDto stationDto){
        return new Station(stationDto.getId(), stationDto.getName(), stationDto.getLocationCode());
    }

    @Override
    public StationDto createStation(StationDto stationDto) {
        Station station = mapToEntity(stationDto);
        Station savedStation = stationRepository.save(station);
        return mapToDto(savedStation);
    }

    @Override
    public StationDto getStationById(Long id) {
        Station station = stationRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Station not found with id: " + id)
        );
        return mapToDto(station);
    }

    @Override
    public List<StationDto> getAllStations() {
        List<Station> stations = stationRepository.findAll();
        return stations.stream().map(this::mapToDto).collect(Collectors.toList());
    }
}
