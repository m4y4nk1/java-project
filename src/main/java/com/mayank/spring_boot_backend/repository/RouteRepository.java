package com.mayank.spring_boot_backend.repository;

import com.mayank.spring_boot_backend.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RouteRepository extends JpaRepository<Route, Long> {
    List<Route> findBySourceStationIdAndDestinationStationId(Long sourceStationId, Long destinationStationId);
}
