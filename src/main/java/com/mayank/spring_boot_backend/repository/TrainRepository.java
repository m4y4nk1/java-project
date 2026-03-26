package com.mayank.spring_boot_backend.repository;

import com.mayank.spring_boot_backend.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainRepository extends JpaRepository<Train, Long> {
}
