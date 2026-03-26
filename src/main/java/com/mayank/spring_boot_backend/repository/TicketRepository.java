package com.mayank.spring_boot_backend.repository;

import com.mayank.spring_boot_backend.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByUserIdOrderByBookingTimeDesc(Long userId);
}
