package com.mayank.spring_boot_backend.service.impl;

import com.mayank.spring_boot_backend.dto.PaymentDto;
import com.mayank.spring_boot_backend.entity.Payment;
import com.mayank.spring_boot_backend.entity.Ticket;
import com.mayank.spring_boot_backend.exception.ResourceNotFoundException;
import com.mayank.spring_boot_backend.repository.PaymentRepository;
import com.mayank.spring_boot_backend.repository.TicketRepository;
import com.mayank.spring_boot_backend.service.EmailService;
import com.mayank.spring_boot_backend.service.PaymentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final TicketRepository ticketRepository;
    private final EmailService emailService;

    public PaymentServiceImpl(PaymentRepository paymentRepository, TicketRepository ticketRepository, EmailService emailService) {
        this.paymentRepository = paymentRepository;
        this.ticketRepository = ticketRepository;
        this.emailService = emailService;
    }

    @Override
    public PaymentDto processPayment(Long ticketId, Double amount) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + ticketId));

        Payment payment = new Payment();
        payment.setTicket(ticket);
        payment.setAmount(amount);
        // Simulate a payment processor logic. Always approve for now.
        payment.setStatus("SUCCESS");
        payment.setPaymentTime(LocalDateTime.now());
        payment.setTransactionId(UUID.randomUUID().toString());

        Payment savedPayment = paymentRepository.save(payment);
        
        // Trigger Email Mock asynchronously or synchronously
        emailService.sendTicketConfirmationEmail(ticket.getUser().getEmail(), ticket);
        
        return mapToDto(savedPayment);
    }

    @Override
    public PaymentDto getPaymentByTicketId(Long ticketId) {
        Payment payment = paymentRepository.findByTicketId(ticketId);
        if(payment == null){
            throw new ResourceNotFoundException("Payment not found for ticket id: " + ticketId);
        }
        return mapToDto(payment);
    }

    private PaymentDto mapToDto(Payment payment) {
        return new PaymentDto(
            payment.getId(),
            payment.getTicket().getId(),
            payment.getAmount(),
            payment.getStatus(),
            payment.getPaymentTime(),
            payment.getTransactionId()
        );
    }
}
