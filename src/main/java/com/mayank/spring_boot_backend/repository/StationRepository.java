package com.mayank.spring_boot_backend.repository;

import com.mayank.spring_boot_backend.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StationRepository extends JpaRepository<Station, Long> {
}
