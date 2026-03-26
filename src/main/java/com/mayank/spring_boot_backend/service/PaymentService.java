package com.mayank.spring_boot_backend.service;

import com.mayank.spring_boot_backend.dto.PaymentDto;

public interface PaymentService {
    PaymentDto processPayment(Long ticketId, Double amount);
    PaymentDto getPaymentByTicketId(Long ticketId);
}
