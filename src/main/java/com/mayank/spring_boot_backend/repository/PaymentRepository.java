package com.mayank.spring_boot_backend.repository;

import com.mayank.spring_boot_backend.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Payment findByTicketId(Long ticketId);
}
